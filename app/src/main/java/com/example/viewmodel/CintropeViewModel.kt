package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.MockDataProvider
import com.example.model.AiInsight
import com.example.model.CartItem
import com.example.model.CommercialSector
import com.example.model.Driver
import com.example.model.NotificationType
import com.example.model.Order
import com.example.model.OrderStatus
import com.example.model.Product
import com.example.model.ShiftSession
import com.example.model.SmartNotification
import com.example.model.UserRole
import com.example.service.AiCoreService
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

enum class AppScreen(val title: String, val icon: String) {
    AUTH("Roles & Tenant", "lock"),
    SHIFT_OPEN("Apertura de Caja", "storefront"),
    POS("POS Táctil", "point_of_sale"),
    AI_CORE("IA Core Agente", "psychology"),
    LOGISTICS("Logística & GPS", "local_shipping"),
    NOTIFICATIONS("Notificaciones", "notifications"),
    CASH_CLOSE("Cierre & Reportes", "analytics"),
    COMPLIANCE("Legal & EULA", "gavel")
}

data class CintropeUiState(
    val currentRole: UserRole = UserRole.ADMIN_GENERAL,
    val currentSector: CommercialSector = CommercialSector.FOOD,
    val currentScreen: AppScreen = AppScreen.POS,
    val activeShift: ShiftSession? = null,
    val shiftHistory: List<ShiftSession> = emptyList(),
    val allProducts: List<Product> = emptyList(),
    val cartItems: List<CartItem> = emptyList(),
    val orders: List<Order> = emptyList(),
    val drivers: List<Driver> = emptyList(),
    val notifications: List<SmartNotification> = emptyList(),
    val aiInsights: List<AiInsight> = emptyList(),
    val isAiProcessing: Boolean = false,
    val configurableTaxRate: Double = 0.16,
    val searchQuery: String = "",
    val selectedCategory: String? = null,
    val statusMessage: String? = null
) {
    val currentSectorProducts: List<Product>
        get() = allProducts.filter { it.sector == currentSector }

    val filteredProducts: List<Product>
        get() = currentSectorProducts.filter { product ->
            val matchesCategory = selectedCategory == null || product.category == selectedCategory
            val matchesSearch = searchQuery.isBlank() ||
                    product.name.contains(searchQuery, ignoreCase = true) ||
                    product.barcode.contains(searchQuery) ||
                    product.category.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }

    val cartSubtotal: Double
        get() = cartItems.sumOf { it.product.price * it.quantity }

    val cartTax: Double
        get() = cartSubtotal * configurableTaxRate

    val cartTotal: Double
        get() = cartSubtotal + cartTax

    val cartItemsCount: Int
        get() = cartItems.sumOf { it.quantity }

    val unreadNotificationsCount: Int
        get() = notifications.count { !it.isRead }
}

class CintropeViewModel(
    private val aiService: AiCoreService = AiCoreService()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CintropeUiState(
            allProducts = MockDataProvider.getInitialProducts(),
            drivers = MockDataProvider.getDrivers(),
            notifications = MockDataProvider.getInitialNotifications()
        )
    )
    val uiState: StateFlow<CintropeUiState> = _uiState.asStateFlow()

    init {
        // Automatically initialize an active shift so the app is ready for POS action immediately
        openShift(
            operatorName = "Carlos R. Mendez",
            branch = "Sede Central CyberHub #01",
            initialCash = 150.00
        )
        // Add sample orders for realistic dashboard
        seedInitialOrders()
    }

    private fun seedInitialOrders() {
        val dateNow = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val order1 = Order(
            id = "ORD-${UUID.randomUUID().toString().take(6).uppercase()}",
            invoiceNumber = "FAC-2026-0038",
            customerName = "Valeria Gómez",
            customerPhone = "+51 988 123 456",
            itemsSummary = "2x Cyber Burger Doble Bacon, 1x Nitro Quantum",
            subtotal = 22.50,
            taxAmount = 3.60,
            totalAmount = 26.10,
            paymentMethod = "Tarjeta de Crédito / POS",
            status = OrderStatus.EN_CAMINO,
            driverName = "Alex CyberRider",
            destinationAddress = "Av. Los Próceres 812, CyberDistrict",
            latitude = -12.046374,
            longitude = -77.042793,
            createdAt = "$dateNow (hace 20m)"
        )
        val order2 = Order(
            id = "ORD-${UUID.randomUUID().toString().take(6).uppercase()}",
            invoiceNumber = "FAC-2026-0039",
            customerName = "Ing. Roberto Salazar",
            customerPhone = "+51 977 456 789",
            itemsSummary = "1x Licencia EDR Endpoint Zero-Trust",
            subtotal = 199.00,
            taxAmount = 41.79,
            totalAmount = 240.79,
            paymentMethod = "Transferencia Cripto (USDT)",
            status = OrderStatus.ENTREGADO,
            driverName = null,
            destinationAddress = "Edificio TechTower Piso 14",
            createdAt = "$dateNow (hace 45m)"
        )
        _uiState.update { it.copy(orders = listOf(order1, order2)) }
    }

    fun navigateTo(screen: AppScreen) {
        _uiState.update { it.copy(currentScreen = screen, statusMessage = null) }
    }

    fun setUserRole(role: UserRole) {
        _uiState.update {
            it.copy(
                currentRole = role,
                statusMessage = "Perfil cambiado a: ${role.label}"
            )
        }
    }

    fun setCommercialSector(sector: CommercialSector) {
        _uiState.update {
            it.copy(
                currentSector = sector,
                configurableTaxRate = sector.taxRate,
                selectedCategory = null,
                searchQuery = "",
                statusMessage = "Sector activo: ${sector.title}"
            )
        }
    }

    fun setTaxRate(newRate: Double) {
        _uiState.update { it.copy(configurableTaxRate = newRate) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setSelectedCategory(category: String?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    // 3. SHIFT OPENING MODULE
    fun openShift(operatorName: String, branch: String, initialCash: Double) {
        val now = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())
        val shiftId = "SHIFT-" + SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date()) + "-" +
                (1000..9999).random()

        val newShift = ShiftSession(
            id = shiftId,
            operatorName = if (operatorName.isBlank()) "Operador Sistema" else operatorName,
            branch = if (branch.isBlank()) "Sucursal Matriz" else branch,
            initialCash = if (initialCash < 0) 0.0 else initialCash,
            openedAt = now,
            isActive = true
        )

        _uiState.update {
            it.copy(
                activeShift = newShift,
                statusMessage = "Turno #$shiftId abierto con éxito. Fondo: $${String.format(Locale.US, "%.2f", newShift.initialCash)}"
            )
        }

        addNotification(
            title = "🟢 Turno de Caja Aperturado",
            message = "Operador: ${newShift.operatorName} en ${newShift.branch} con fondo inicial de $${String.format(Locale.US, "%.2f", newShift.initialCash)}",
            type = NotificationType.SHIFT_REMINDER
        )
    }

    // 7. CASH CLOSE MODULE
    fun closeShift(realCashCounted: Double): ShiftSession? {
        val current = _uiState.value.activeShift ?: return null
        val now = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())

        val diff = realCashCounted - current.expectedCash
        val closedShift = current.copy(
            isActive = false,
            closedAt = now,
            realCashCounted = realCashCounted,
            cashDifference = diff
        )

        _uiState.update { state ->
            state.copy(
                activeShift = null,
                shiftHistory = state.shiftHistory + closedShift,
                statusMessage = "Turno #${closedShift.id} cerrado. Diferencia: $${String.format(Locale.US, "%.2f", diff)}"
            )
        }

        addNotification(
            title = "🔴 Turno de Caja Cerrado",
            message = "Arqueo completado. Ventas totales: $${String.format(Locale.US, "%.2f", closedShift.totalSales)}. Diferencia: $${String.format(Locale.US, "%.2f", diff)}",
            type = NotificationType.SHIFT_REMINDER
        )

        return closedShift
    }

    // 4. POS TACTIL & CART MODULE
    fun addToCart(product: Product) {
        _uiState.update { state ->
            val existing = state.cartItems.find { it.product.id == product.id }
            val newItems = if (existing != null) {
                state.cartItems.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                state.cartItems + CartItem(product = product, quantity = 1)
            }
            state.copy(cartItems = newItems)
        }
    }

    fun updateCartItemQuantity(productId: String, delta: Int) {
        _uiState.update { state ->
            val existing = state.cartItems.find { it.product.id == productId } ?: return@update state
            val newQuantity = existing.quantity + delta
            val updated = if (newQuantity <= 0) {
                state.cartItems.filter { it.product.id != productId }
            } else {
                state.cartItems.map {
                    if (it.product.id == productId) it.copy(quantity = newQuantity) else it
                }
            }
            state.copy(cartItems = updated)
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyList()) }
    }

    fun checkout(
        paymentMethod: String,
        customerName: String,
        customerPhone: String,
        deliveryAddress: String,
        isDelivery: Boolean = false
    ): Order? {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return null

        val invoiceNum = "FAC-2026-" + (1000..9999).random()
        val orderId = "ORD-" + UUID.randomUUID().toString().take(6).uppercase()
        val dateNow = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())

        val summary = state.cartItems.joinToString(", ") { "${it.quantity}x ${it.product.name}" }

        val newOrder = Order(
            id = orderId,
            invoiceNumber = invoiceNum,
            customerName = if (customerName.isBlank()) "Cliente Mostrador" else customerName,
            customerPhone = if (customerPhone.isBlank()) "+51 900 000 000" else customerPhone,
            itemsSummary = summary,
            subtotal = state.cartSubtotal,
            taxAmount = state.cartTax,
            totalAmount = state.cartTotal,
            paymentMethod = paymentMethod,
            status = if (isDelivery) OrderStatus.EN_PREPARACION else OrderStatus.ENTREGADO,
            driverName = if (isDelivery) null else "Entrega en Mostrador",
            destinationAddress = if (deliveryAddress.isBlank()) "Mostrador Central" else deliveryAddress,
            latitude = -12.046374 + (Math.random() - 0.5) * 0.02,
            longitude = -77.042793 + (Math.random() - 0.5) * 0.02,
            createdAt = dateNow
        )

        // Update active shift sales
        val shift = state.activeShift
        if (shift != null) {
            when {
                paymentMethod.contains("Efectivo", ignoreCase = true) -> {
                    shift.totalCashSales += newOrder.totalAmount
                }
                paymentMethod.contains("Tarjeta", ignoreCase = true) -> {
                    shift.totalCardSales += newOrder.totalAmount
                }
                else -> {
                    shift.totalCryptoSales += newOrder.totalAmount
                }
            }
        }

        // Deduct inventory stock
        val updatedProducts = state.allProducts.map { prod ->
            val inCart = state.cartItems.find { it.product.id == prod.id }
            if (inCart != null) {
                val newStock = (prod.stock - inCart.quantity).coerceAtLeast(0)
                if (newStock <= 3) {
                    addNotification(
                        title = "⚠️ Stock Crítico Inmediato",
                        message = "El producto '${prod.name}' ha bajado a solo $newStock unidades.",
                        type = NotificationType.STOCK_CRITICAL
                    )
                }
                prod.copy(stock = newStock)
            } else {
                prod
            }
        }

        _uiState.update {
            it.copy(
                orders = listOf(newOrder) + it.orders,
                allProducts = updatedProducts,
                cartItems = emptyList(),
                statusMessage = "Venta registrada con éxito. Factura #$invoiceNum por $${String.format(Locale.US, "%.2f", newOrder.totalAmount)}"
            )
        }

        // Trigger smart digital notifications
        addNotification(
            title = "🧾 Factura $invoiceNum Generada",
            message = "Enviada automáticamente al WhatsApp de ${newOrder.customerName} (${newOrder.customerPhone})",
            type = NotificationType.WHATSAPP_INVOICE,
            invoiceRef = invoiceNum
        )

        return newOrder
    }

    // 5. LOGISTICS & GPS MODULE
    fun assignDriver(orderId: String, driverId: String) {
        val driver = _uiState.value.drivers.find { it.id == driverId } ?: return
        _uiState.update { state ->
            val updatedOrders = state.orders.map { order ->
                if (order.id == orderId) {
                    order.copy(
                        status = OrderStatus.ASIGNADO,
                        driverName = driver.name
                    )
                } else order
            }
            state.copy(
                orders = updatedOrders,
                statusMessage = "Pedido #$orderId asignado a ${driver.name}"
            )
        }
    }

    fun updateOrderStatus(orderId: String, newStatus: OrderStatus) {
        _uiState.update { state ->
            val updated = state.orders.map {
                if (it.id == orderId) it.copy(status = newStatus) else it
            }
            state.copy(
                orders = updated,
                statusMessage = "Estado del pedido #$orderId cambiado a: ${newStatus.display}"
            )
        }
    }

    fun simulateGpsAdvance(orderId: String) {
        viewModelScope.launch {
            updateOrderStatus(orderId, OrderStatus.EN_CAMINO)
            delay(1500)
            _uiState.update { state ->
                val updated = state.orders.map {
                    if (it.id == orderId) {
                        it.copy(
                            latitude = it.latitude + 0.0012,
                            longitude = it.longitude + 0.0015
                        )
                    } else it
                }
                state.copy(orders = updated, statusMessage = "Telemetría GPS actualizada: Velocidad 38 km/h. ETA 8 min.")
            }
        }
    }

    // 2. AI CORE AGENT MODULE
    fun requestAiUpsell(customerChatInput: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isAiProcessing = true) }
            val cartProducts = _uiState.value.cartItems.map { it.product }
            val response = aiService.analyzeAndRecommendUpsell(
                cartItems = cartProducts,
                sector = _uiState.value.currentSector,
                customerChatInput = customerChatInput
            )
            val dateStr = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
            val insight = AiInsight(
                id = UUID.randomUUID().toString(),
                title = "Upselling & Cross-selling Recomendado",
                promptUsed = customerChatInput,
                response = response,
                category = "Upselling",
                timestamp = dateStr
            )
            _uiState.update {
                it.copy(
                    aiInsights = listOf(insight) + it.aiInsights,
                    isAiProcessing = false,
                    statusMessage = "Recomendación IA generada con éxito"
                )
            }
        }
    }

    fun requestAiMarketing(objective: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isAiProcessing = true) }
            val response = aiService.generateMarketingCampaign(
                sector = _uiState.value.currentSector,
                objective = objective
            )
            val dateStr = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
            val insight = AiInsight(
                id = UUID.randomUUID().toString(),
                title = "Estrategia de Marketing & Copys Publicitarios",
                promptUsed = objective,
                response = response,
                category = "Marketing",
                timestamp = dateStr
            )
            _uiState.update {
                it.copy(
                    aiInsights = listOf(insight) + it.aiInsights,
                    isAiProcessing = false,
                    statusMessage = "Copys publicitarios generados por el Agente IA"
                )
            }
        }
    }

    fun requestAiExecutiveSummary() {
        viewModelScope.launch {
            _uiState.update { it.copy(isAiProcessing = true) }
            val activeShift = _uiState.value.activeShift ?: ShiftSession(
                id = "DEFAULT",
                operatorName = "Administrador",
                branch = "Sucursal Central",
                initialCash = 100.0,
                openedAt = "Hoy"
            )
            val response = aiService.generateExecutiveDailySummary(
                shift = activeShift,
                sector = _uiState.value.currentSector,
                orderCount = _uiState.value.orders.size
            )
            val dateStr = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
            val insight = AiInsight(
                id = UUID.randomUUID().toString(),
                title = "Resumen Ejecutivo Diario para Administrador",
                promptUsed = "Generación automática de balance operativo",
                response = response,
                category = "Executive",
                timestamp = dateStr
            )
            _uiState.update {
                it.copy(
                    aiInsights = listOf(insight) + it.aiInsights,
                    isAiProcessing = false,
                    statusMessage = "Resumen ejecutivo diario generado"
                )
            }
        }
    }

    // 6. NOTIFICATIONS MODULE
    fun addNotification(title: String, message: String, type: NotificationType, invoiceRef: String? = null) {
        val dateNow = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val notif = SmartNotification(
            id = "NOTIF-${UUID.randomUUID().toString().take(6).uppercase()}",
            title = title,
            message = message,
            type = type,
            timestamp = dateNow,
            invoiceRef = invoiceRef
        )
        _uiState.update { it.copy(notifications = listOf(notif) + it.notifications) }
    }

    fun markNotificationAsRead(id: String) {
        _uiState.update { state ->
            val updated = state.notifications.map {
                if (it.id == id) it.copy(isRead = true) else it
            }
            state.copy(notifications = updated)
        }
    }

    fun clearAllNotifications() {
        _uiState.update { it.copy(notifications = emptyList()) }
    }

    fun dismissStatusMessage() {
        _uiState.update { it.copy(statusMessage = null) }
    }
}

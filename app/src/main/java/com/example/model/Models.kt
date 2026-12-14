package com.example.model

enum class UserRole(val label: String, val badgeColorHex: Long) {
    ADMIN_GENERAL("Administrador General", 0xFF00FF9D),
    OPERADOR_CAJERO("Operador / Cajero", 0xFF00F0FF),
    REPARTIDOR_GPS("Repartidor / GPS", 0xFFA855F7),
    CLIENTE_FINAL("Cliente Final", 0xFFFFB703)
}

enum class CommercialSector(
    val title: String,
    val iconEmoji: String,
    val taxRate: Double,
    val currencySymbol: String
) {
    FOOD("Comida / FastFood", "🍔", 0.10, "$"),
    MINIMARKET("Bodega / Minimarket", "🛒", 0.16, "$"),
    HARDWARE("Ferretería & Industrial", "🛠️", 0.18, "$"),
    CYBERSECURITY("Ciberseguridad Corporativa", "🛡️", 0.21, "$")
}

data class Product(
    val id: String,
    val barcode: String,
    val name: String,
    val category: String,
    val price: Double,
    val stock: Int,
    val sector: CommercialSector,
    val description: String = ""
)

data class CartItem(
    val product: Product,
    var quantity: Int
)

data class ShiftSession(
    val id: String,
    val operatorName: String,
    val branch: String,
    val initialCash: Double,
    val openedAt: String,
    var isActive: Boolean = true,
    var closedAt: String? = null,
    var totalCashSales: Double = 0.0,
    var totalCardSales: Double = 0.0,
    var totalCryptoSales: Double = 0.0,
    var totalExpenses: Double = 0.0,
    var realCashCounted: Double = 0.0,
    var cashDifference: Double = 0.0
) {
    val totalSales: Double
        get() = totalCashSales + totalCardSales + totalCryptoSales

    val expectedCash: Double
        get() = initialCash + totalCashSales - totalExpenses
}

enum class OrderStatus(val display: String, val colorHex: Long) {
    EN_PREPARACION("En Preparación", 0xFFFFB703),
    ASIGNADO("Asignado a Repartidor", 0xFF00F0FF),
    EN_CAMINO("En Camino (GPS)", 0xFFA855F7),
    ENTREGADO("Entregado con Éxito", 0xFF00FF9D)
}

data class Order(
    val id: String,
    val invoiceNumber: String,
    val customerName: String,
    val customerPhone: String,
    val itemsSummary: String,
    val subtotal: Double,
    val taxAmount: Double,
    val totalAmount: Double,
    val paymentMethod: String,
    var status: OrderStatus = OrderStatus.EN_PREPARACION,
    var driverName: String? = null,
    var destinationAddress: String = "Av. Principal #452, CyberCity",
    var latitude: Double = -12.046374,
    var longitude: Double = -77.042793,
    val createdAt: String
)

data class Driver(
    val id: String,
    val name: String,
    val vehicle: String,
    val phone: String,
    var isAvailable: Boolean = true
)

enum class NotificationType {
    WHATSAPP_INVOICE,
    EMAIL_RECEIPT,
    STOCK_CRITICAL,
    SHIFT_REMINDER,
    SYSTEM_AI
}

data class SmartNotification(
    val id: String,
    val title: String,
    val message: String,
    val type: NotificationType,
    val timestamp: String,
    var isRead: Boolean = false,
    val invoiceRef: String? = null
)

data class AiInsight(
    val id: String,
    val title: String,
    val promptUsed: String,
    val response: String,
    val category: String, // "Upselling", "Marketing", "Executive"
    val timestamp: String
)

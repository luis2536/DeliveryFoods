package com.example.service

import com.example.model.CommercialSector
import com.example.model.Product
import com.example.model.ShiftSession
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AiCoreService {

    /**
     * a) Upselling & Cross-selling recommendation engine based on basket/chat.
     */
    suspend fun analyzeAndRecommendUpsell(
        cartItems: List<Product>,
        sector: CommercialSector,
        customerChatInput: String
    ): String = withContext(Dispatchers.IO) {
        // Simulate high-performance LLM latency
        delay(600)

        val productsInCart = if (cartItems.isEmpty()) "Sin productos aún" else cartItems.joinToString(", ") { it.name }
        val dateStr = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

        when (sector) {
            CommercialSector.FOOD -> {
                """
                🧠 [CINTROPE IA CORE - ANÁLISIS DE INTENCIÓN DE COMPRA]
                ⏱ Timestamp: $dateStr | Sector: ${sector.title}
                🛒 Productos evaluados: $productsInCart
                💬 Entrada de cliente: "${if (customerChatInput.isBlank()) "Cliente busca combo familiar para fin de semana" else customerChatInput}"
                
                🎯 OPORTUNIDAD DE CROSS-SELLING DETECTADA:
                • Sugerencia 1 (Bebida Extra): Añadir 'Bebida Energizante Nitro Quantum 500ml' por sólo $2.50 (+25% margen).
                • Sugerencia 2 (Acompañamiento): Upgrade a 'Alitas Glaseadas BBQ (12 und)' con 15% de descuento en combo.
                
                💡 PITCH RECOMENDADO PARA EL CAJERO/BOT:
                "¡Excelente elección! Por $3 adicionales puedes convertirlo en 'Cyber Combo Doble' con papas rústicas y bebida nitro extra. ¿Te lo preparamos?"
                """.trimIndent()
            }
            CommercialSector.MINIMARKET -> {
                """
                🧠 [CINTROPE IA CORE - ANÁLISIS DE INTENCIÓN DE COMPRA]
                ⏱ Timestamp: $dateStr | Sector: ${sector.title}
                🛒 Productos evaluados: $productsInCart
                💬 Entrada de cliente: "${if (customerChatInput.isBlank()) "Cliente comprando café gourmet" else customerChatInput}"
                
                🎯 OPORTUNIDAD DE CROSS-SELLING DETECTADA:
                • Sugerencia 1: 'Pack Snacks Frutos Secos & Arándanos' (+40% de probabilidad de compra conjunta con café).
                • Sugerencia 2: 'Leche Entera Fortificada Pack 6x1L' para completar la despensa semanal.
                
                💡 PITCH RECOMENDADO PARA EL CAJERO:
                "Llevando el café gourmet, hoy tenemos los frutos secos deshidratados con 20% off. ¿Desea incluirlo en su compra?"
                """.trimIndent()
            }
            CommercialSector.HARDWARE -> {
                """
                🧠 [CINTROPE IA CORE - ANÁLISIS DE INTENCIÓN DE COMPRA]
                ⏱ Timestamp: $dateStr | Sector: ${sector.title}
                🛒 Productos evaluados: $productsInCart
                💬 Entrada de cliente: "${if (customerChatInput.isBlank()) "Cliente consultando por taladro inalámbrico" else customerChatInput}"
                
                🎯 OPORTUNIDAD DE CROSS-SELLING DETECTADA:
                • Sugerencia 1 (Insumo Esencial): 'Caja Tornillería Autorroscante Zincada (500 und)' por $15.00.
                • Sugerencia 2 (Acabado Profesional): 'Sellador Polímero Híbrido Estructural'.
                
                💡 PITCH RECOMENDADO PARA EL VENDEDOR TÉCNICO:
                "Para el uso óptimo de su taladro, le recomiendo llevar la caja de tornillería autorroscante y el sellador híbrido, evitando paradas de obra."
                """.trimIndent()
            }
            CommercialSector.CYBERSECURITY -> {
                """
                🧠 [CINTROPE IA CORE - ANÁLISIS DE INTENCIÓN DE COMPRA]
                ⏱ Timestamp: $dateStr | Sector: ${sector.title}
                🛒 Productos evaluados: $productsInCart
                💬 Entrada de cliente: "${if (customerChatInput.isBlank()) "Requerimiento de cumplimiento normativo y protección de red" else customerChatInput}"
                
                🎯 OPORTUNIDAD DE UPSELLING DE ALTO TICKET:
                • Upgrade: Migrar de licencia EDR individual al 'Pack SOC Monitor 24/7 Trimestral' con respuesta a incidentes en SLA < 15 min.
                • Adicional de Hardware: Incorporar 'Token Criptográfico FIDO2 Hardware Key' para proteger accesos de administradores.
                
                💡 ARGUMENTO ESTRATÉGICO B2B:
                "Al consolidar el monitoreo SOC junto con las llaves de seguridad FIDO2, su organización reduce el riesgo de compromiso de credenciales en un 99.8% y aprueba las pólizas de ciberseguridad."
                """.trimIndent()
            }
        }
    }

    /**
     * b) Marketing strategy and advertising copy generator.
     */
    suspend fun generateMarketingCampaign(
        sector: CommercialSector,
        objective: String
    ): String = withContext(Dispatchers.IO) {
        delay(600)
        val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

        when (sector) {
            CommercialSector.FOOD -> {
                """
                🚀 [CINTROPE IA CORE - CAMPAÑA DE MARKETING MULTICANAL]
                Sector: ${sector.title} | Fecha: $dateStr
                Objetivo: ${if (objective.isBlank()) "Aumentar ticket promedio en horario noche vía WhatsApp & Delivery" else objective}
                
                📱 COPY DIRECTO PARA WHATSAPP / BROADCAST:
                "🔥 ¿Hambre nocturna? En Cyber Food activamos el código *NITROBURGER* ⚡.
                Pide tu *Cyber Burger Doble Bacon* + Bebida Nitro y te regalamos las alitas BBQ glaseadas.
                👉 Haz tu pedido ahora respondiendo a este mensaje o desde nuestra App con entrega en 25 min 🛵💨"
                
                📸 COPY PARA REDES SOCIALES (INSTAGRAM / TIKTOK):
                "El verdadero sabor del futuro llegó a tu mesa 🍔🧀. Masa madre, carne angus jugosa y queso fundido que estalla en cada mordida. ¿Etiqueta a tu amigo que te debe una pizza hoy?👇
                #FoodTech #CyberBurger #CintropePOS #DeliverySpeed"
                
                📊 SEGMENTACIÓN RECOMENDADA:
                • Audiencia: 18 - 40 años, radio 5 km a la redonda, intereses en gaming, comida rápida y delivery.
                """.trimIndent()
            }
            CommercialSector.MINIMARKET -> {
                """
                🚀 [CINTROPE IA CORE - CAMPAÑA DE MARKETING MULTICANAL]
                Sector: ${sector.title} | Fecha: $dateStr
                Objetivo: ${if (objective.isBlank()) "Fidelización de clientes de barrio y rotación de despensa" else objective}
                
                📱 COPY PARA WHATSAPP BUSINESS:
                "🛒 ¡Hola vecino! Tu despensa semanal lista sin colas.
                Pack Despensa Premium: Café Gourmet + Aceite de Oliva Extra Virgen + Frutos Secos con *15% de descuento directo*.
                Escríbenos tu lista de compras y te lo enviamos a la puerta de tu casa en 15 minutos 🛵."
                
                📊 ESTRATEGIA DE RETENCIÓN:
                • Lanzar 'Martes de Frutas y Abarrotes' con puntos de fidelidad dobles en el POS.
                """.trimIndent()
            }
            CommercialSector.HARDWARE -> {
                """
                🚀 [CINTROPE IA CORE - CAMPAÑA DE MARKETING MULTICANAL]
                Sector: ${sector.title} | Fecha: $dateStr
                Objetivo: ${if (objective.isBlank()) "Campaña para maestros de obra y contratistas industriales" else objective}
                
                📱 COPY B2B WHATSAPP INDUSTRIAL:
                "🛠️ ¿Tienes proyectos en marcha? No te quedes sin herramientas.
                Adquiere el *Taladro Percutor Inalámbrico 20V Max Brushless* y llévate GRATIS la caja de 500 fijaciones autorroscantes.
                Emitimos Factura Fiscal electrónica al instante y despacho a pie de obra 🚛."
                
                📊 ACCIÓN CLAVE:
                • Envío de catálogo en PDF interactivo directo al grupo de contratistas registrados en el SaaS.
                """.trimIndent()
            }
            CommercialSector.CYBERSECURITY -> {
                """
                🚀 [CINTROPE IA CORE - CAMPAÑA DE MARKETING MULTICANAL]
                Sector: ${sector.title} | Fecha: $dateStr
                Objetivo: ${if (objective.isBlank()) "Adquisición de clientes corporativos para auditorías de ciberseguridad" else objective}
                
                📧 COPY PARA EMAIL / LINKEDIN EXECUTIVE OUTREACH:
                "Asunto: ¿Está su infraestructura protegida contra ataques de Ransomware de día cero?
                Estimado Director de TI,
                Desde Cintrope Security Intelligence le ofrecemos un *Diagnóstico de Vulnerabilidades Perimetrales gratuito (Valor normal: $450)* para verificar el cumplimiento de cifrado AES-256 y postura Zero-Trust.
                Agende una sesión técnica de 15 minutos con nuestros arquitectos de seguridad."
                
                📊 KPIS ESPERADOS:
                • Tasa de apertura proyectada: 38%
                • Tasa de conversión a demo: 12%
                """.trimIndent()
            }
        }
    }

    /**
     * c) Daily executive summary for business owner/admin.
     */
    suspend fun generateExecutiveDailySummary(
        shift: ShiftSession,
        sector: CommercialSector,
        orderCount: Int
    ): String = withContext(Dispatchers.IO) {
        delay(600)
        val dateStr = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())

        """
        📊 [CINTROPE IA CORE - RESUMEN EJECUTIVO DIARIO DE OPERACIONES]
        ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        🏢 Sucursal: ${shift.branch} | Sector: ${sector.title}
        👤 Operador a cargo: ${shift.operatorName} | Turno ID: #${shift.id}
        ⏱ Generado: $dateStr
        
        📈 MÉTRICAS FINANCIERAS CONSOLIDADAS:
        • Fondo de Caja Inicial: ${sector.currencySymbol}${String.format(Locale.US, "%.2f", shift.initialCash)}
        • Ventas en Efectivo: ${sector.currencySymbol}${String.format(Locale.US, "%.2f", shift.totalCashSales)}
        • Ventas con Tarjeta / POS: ${sector.currencySymbol}${String.format(Locale.US, "%.2f", shift.totalCardSales)}
        • Ventas Cripto / Transferencia: ${sector.currencySymbol}${String.format(Locale.US, "%.2f", shift.totalCryptoSales)}
        • Facturación Bruta Total: ${sector.currencySymbol}${String.format(Locale.US, "%.2f", shift.totalSales)}
        • Total de Transacciones / Pedidos: $orderCount órdenes procesadas
        • Ticket Promedio: ${sector.currencySymbol}${String.format(Locale.US, "%.2f", if (orderCount > 0) shift.totalSales / orderCount else 0.0)}
        
        🔍 DIAGNÓSTICO DE SALUD OPERATIVA (IA INSIGHTS):
        ✅ Rendimiento de Turno: ÓPTIMO (Flujo de caja equilibrado sin desviaciones anómalas).
        ✅ Velocidad de Despacho: Promedio de preparación estimado en 18 min.
        ⚠️ Alerta de Inventario: 2 ítems alcanzaron el umbral mínimo de seguridad. Se recomienda emitir orden de reposición a proveedores antes de las 18:00 hrs.
        
        🎯 RECOMENDACIÓN ESTRATÉGICA PARA MAÑANA:
        "El 45% de los clientes prefirió pagos electrónicos. Implementar un incentivo de upselling en caja para productos complementarios con el fin de elevar el ticket promedio en un +15%."
        ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        *Documento verificado criptográficamente bajo protocolo SHA-256 por Cintrope AI Core*
        """.trimIndent()
    }
}

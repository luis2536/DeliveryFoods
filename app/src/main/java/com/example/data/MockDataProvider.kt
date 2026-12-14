package com.example.data

import com.example.model.CommercialSector
import com.example.model.Driver
import com.example.model.NotificationType
import com.example.model.Product
import com.example.model.SmartNotification

object MockDataProvider {

    fun getInitialProducts(): List<Product> = listOf(
        // Food / Fast Food Sector
        Product(
            id = "F-01",
            barcode = "775001001",
            name = "Cyber Burger Doble Bacon",
            category = "Hamburguesas",
            price = 9.50,
            stock = 45,
            sector = CommercialSector.FOOD,
            description = "Carne angus 200g, doble queso cheddar, salsa ahumada cyber y papas rústicas"
        ),
        Product(
            id = "F-02",
            barcode = "775001002",
            name = "Pizza Neon Pepperoni XXL",
            category = "Pizzas",
            price = 14.90,
            stock = 28,
            sector = CommercialSector.FOOD,
            description = "Masa madre crocante con queso mozzarella fundido y pepperoni premium"
        ),
        Product(
            id = "F-03",
            barcode = "775001003",
            name = "Combo Alitas Glaseadas BBQ (12 und)",
            category = "Snacks & Entradas",
            price = 11.00,
            stock = 32,
            sector = CommercialSector.FOOD,
            description = "Alitas crocantes bañadas en salsa BBQ bourbon con dip blue cheese"
        ),
        Product(
            id = "F-04",
            barcode = "775001004",
            name = "Bebida Energizante Nitro Quantum 500ml",
            category = "Bebidas",
            price = 3.50,
            stock = 120,
            sector = CommercialSector.FOOD,
            description = "Refresco gasificado zero azúcar con taurina y electrolitos"
        ),

        // Minimarket / Bodega Sector
        Product(
            id = "M-01",
            barcode = "775002001",
            name = "Pack Café Tostado Gourmet 500g",
            category = "Abarrotes",
            price = 8.20,
            stock = 60,
            sector = CommercialSector.MINIMARKET,
            description = "Café de grano selecto origen de altura tueste medio"
        ),
        Product(
            id = "M-02",
            barcode = "775002002",
            name = "Aceite de Oliva Extra Virgen 1L",
            category = "Despensa",
            price = 12.50,
            stock = 18,
            sector = CommercialSector.MINIMARKET,
            description = "Prensado en frío acidez menor a 0.2% botella oscura"
        ),
        Product(
            id = "M-03",
            barcode = "775002003",
            name = "Pack Snacks Frutos Secos & Arándanos",
            category = "Snacks",
            price = 4.20,
            stock = 85,
            sector = CommercialSector.MINIMARKET,
            description = "Nueces, almendras, castañas y arándanos deshidratados 250g"
        ),
        Product(
            id = "M-04",
            barcode = "775002004",
            name = "Leche Entera Fortificada Pack 6x1L",
            category = "Lácteos",
            price = 9.80,
            stock = 4, // Stock crítico
            sector = CommercialSector.MINIMARKET,
            description = "Leche UHT con vitaminas A y D envase tetra brik"
        ),

        // Ferretería & Industrial Sector
        Product(
            id = "H-01",
            barcode = "775003001",
            name = "Taladro Percutor Inalámbrico 20V Max",
            category = "Herramientas Eléctricas",
            price = 89.00,
            stock = 14,
            sector = CommercialSector.HARDWARE,
            description = "Motor brushless con 2 baterías de litio y maletín de transporte"
        ),
        Product(
            id = "H-02",
            barcode = "775003002",
            name = "Juego de Llaves de Impacto y Carraca (46 pzs)",
            category = "Herramientas Manuales",
            price = 34.50,
            stock = 25,
            sector = CommercialSector.HARDWARE,
            description = "Acero al cromo-vanadio tratado térmicamente en estuche de alta resistencia"
        ),
        Product(
            id = "H-03",
            barcode = "775003003",
            name = "Caja Tornillería Autorroscante Zincada (500 und)",
            category = "Fijaciones",
            price = 15.00,
            stock = 50,
            sector = CommercialSector.HARDWARE,
            description = "Medidas surtidas con cabeza hexagonal y punta broca autoperforante"
        ),
        Product(
            id = "H-04",
            barcode = "775003004",
            name = "Sellador Polímero Híbrido Estructural",
            category = "Adhesivos & Sellantes",
            price = 11.20,
            stock = 3, // Stock crítico
            sector = CommercialSector.HARDWARE,
            description = "Sellado elástico ultra fuerte resistente a la intemperie y rayos UV"
        ),

        // Ciberseguridad Corporativa Sector
        Product(
            id = "C-01",
            barcode = "775004001",
            name = "Licencia EDR Endpoint Zero-Trust (Anual)",
            category = "Software & Licencias",
            price = 199.00,
            stock = 999,
            sector = CommercialSector.CYBERSECURITY,
            description = "Protección de endpoints con análisis heurístico de amenazas y sandbox en nube"
        ),
        Product(
            id = "C-02",
            barcode = "775004002",
            name = "Auditoría de Vulnerabilidades y Pentesting",
            category = "Servicios Profesionales",
            price = 450.00,
            stock = 20,
            sector = CommercialSector.CYBERSECURITY,
            description = "Escaneo exhaustivo OWASP Top 10 con informe ejecutivo de remediación"
        ),
        Product(
            id = "C-03",
            barcode = "775004003",
            name = "Token Criptográfico FIDO2 Hardware Key",
            category = "Hardware Criptográfico",
            price = 45.00,
            stock = 65,
            sector = CommercialSector.CYBERSECURITY,
            description = "Autenticación multifactor sin contraseñas con certificación militar FIPS 140-3"
        ),
        Product(
            id = "C-04",
            barcode = "775004004",
            name = "Suscripción SOC Monitor 24/7 (Trimestral)",
            category = "Monitoreo Gestionado",
            price = 850.00,
            stock = 10,
            sector = CommercialSector.CYBERSECURITY,
            description = "Centro de operaciones de seguridad con respuesta a incidentes en tiempo real"
        )
    )

    fun getDrivers(): List<Driver> = listOf(
        Driver("DRV-01", "Alex CyberRider", "Moto Pulsar 200 NS - Placa CYB-90", "+51 987 654 321", isAvailable = true),
        Driver("DRV-02", "Elena Volt", "Scooter Eléctrico Niu NQi", "+51 912 345 678", isAvailable = true),
        Driver("DRV-03", "Marcus Knight", "Van Logística Ford Transit", "+51 945 112 233", isAvailable = false)
    )

    fun getInitialNotifications(): List<SmartNotification> = listOf(
        SmartNotification(
            id = "NOTIF-01",
            title = "⚠️ Alerta de Stock Crítico",
            message = "El producto 'Sellador Polímero Híbrido' tiene solo 3 unidades en almacén.",
            type = NotificationType.STOCK_CRITICAL,
            timestamp = "10:30 AM"
        ),
        SmartNotification(
            id = "NOTIF-02",
            title = "📲 Factura Enviada a WhatsApp",
            message = "Factura digital FAC-2026-0042 enviada satisfactoriamente al cliente Roberto M.",
            type = NotificationType.WHATSAPP_INVOICE,
            timestamp = "09:45 AM",
            invoiceRef = "FAC-2026-0042"
        ),
        SmartNotification(
            id = "NOTIF-03",
            title = "🤖 Sugerencia IA Core",
            message = "Pico de demanda detectado en Comida Rápida. Generar campaña de Cross-selling recomendada.",
            type = NotificationType.SYSTEM_AI,
            timestamp = "09:15 AM"
        )
    )

    val LEGAL_TERMS_TEXT = """
        1. OBJETO Y ALCANCE DE LA PLATAFORMA SAAS
        Cintrope AI-Enterprise SaaS Core es un sistema modular de gestión empresarial, punto de venta táctil (POS), orquestación logística y analítica impulsada por inteligencia artificial bajo licencia de uso de software por suscripción (SaaS).
        
        2. MODELO DE DATOS LOCAL-FIRST Y SOBERANÍA
        La arquitectura prioriza el almacenamiento seguro en el dispositivo local, garantizando disponibilidad continua (99.99%) incluso en escenarios de desconexión de red o entornos aislados tipo Termux/Edge.
        
        3. DERECHOS DE PROPIEDAD INTELECTUAL
        Todos los algoritmos de recomendación inteligente, interfaces cyber-dark, esquemas de bases de datos y marcas registradas son propiedad exclusiva de Cintrope Tech Enterprise Solutions.
    """.trimIndent()

    val LEGAL_PRIVACY_TEXT = """
        ESTÁNDAR DE CIFRADO MILITAR AES-256 Y ZERO-KNOWLEDGE
        1. Cifrado en Reposo: Todos los registros de ventas, información de clientes y fondos de caja se encriptan localmente mediante Advanced Encryption Standard con claves simétricas de 256 bits (AES-256-GCM).
        
        2. Privacidad de Conversaciones y Agente IA:
        Las interacciones procesadas por el motor de IA respetan la anonimización de datos de extremo a extremo (Zero-PII leakage). Ninguna tarjeta bancaria ni contraseña se transmite en texto claro a modelos LLM.
        
        3. Cumplimiento Normativo Internacional:
        Adaptado a regulaciones de protección de datos personales (GDPR UE, LGPD y normativas latinoamericanas de facturación fiscal electrónica).
    """.trimIndent()

    val LEGAL_EULA_TEXT = """
        ACUERDO DE LICENCIA DE USUARIO FINAL SAAS (EULA B2B / B2C)
        El presente acuerdo regula el uso comercial entre Cintrope Enterprise y el Licenciatario.
        
        - Cláusula de Responsabilidad Operativa: El titular de la licencia es responsable de la exactitud de los arqueos de caja, tarifas de IVA configuradas en su jurisdicción fiscal y auditorías de inventario.
        - Integridad Criptográfica: Queda prohibida la descompilación o alteración maliciosa de los módulos de facturación y firmas SHA-256 de auditoría.
        - Vigencia: La licencia permanecerá activa conforme a los términos de suscripción contratados.
    """.trimIndent()
}

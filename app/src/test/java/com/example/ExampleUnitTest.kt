package com.example

import com.example.model.CommercialSector
import com.example.model.OrderStatus
import com.example.model.Product
import com.example.model.ShiftSession
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun testCartCalculationsAndTax() {
        val product = Product(
            id = "TEST-1",
            barcode = "123456",
            name = "Test Item",
            category = "General",
            price = 10.0,
            stock = 20,
            sector = CommercialSector.FOOD
        )
        val quantity = 3
        val subtotal = product.price * quantity
        val taxRate = 0.16
        val tax = subtotal * taxRate
        val total = subtotal + tax

        assertEquals(30.0, subtotal, 0.001)
        assertEquals(4.80, tax, 0.001)
        assertEquals(34.80, total, 0.001)
    }

    @Test
    fun testShiftBalanceCalculations() {
        val shift = ShiftSession(
            id = "SHIFT-001",
            operatorName = "Carlos Mendez",
            branch = "CyberHub",
            initialCash = 100.0,
            openedAt = "2026-11-09 08:00:00"
        )
        shift.totalCashSales = 250.0
        shift.totalCardSales = 150.0
        shift.totalCryptoSales = 50.0
        shift.totalExpenses = 20.0

        assertEquals(450.0, shift.totalSales, 0.001)
        assertEquals(330.0, shift.expectedCash, 0.001)

        val countedCash = 330.0
        val diff = countedCash - shift.expectedCash
        assertEquals(0.0, diff, 0.001)
    }

    @Test
    fun testOrderStatusOrder() {
        val statuses = OrderStatus.values()
        assertTrue(statuses.contains(OrderStatus.EN_PREPARACION))
        assertTrue(statuses.contains(OrderStatus.ASIGNADO))
        assertTrue(statuses.contains(OrderStatus.EN_CAMINO))
        assertTrue(statuses.contains(OrderStatus.ENTREGADO))
    }
}

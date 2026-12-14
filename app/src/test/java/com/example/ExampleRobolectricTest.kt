package com.example

import com.example.model.UserRole
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleRobolectricTest {

    @Test
    fun testRolesIntegrity() {
        assertEquals("Administrador General", UserRole.ADMIN_GENERAL.label)
        assertEquals("Operador / Cajero", UserRole.OPERADOR_CAJERO.label)
        assertEquals("Repartidor / GPS", UserRole.REPARTIDOR_GPS.label)
        assertEquals("Cliente Final", UserRole.CLIENTE_FINAL.label)
    }
}

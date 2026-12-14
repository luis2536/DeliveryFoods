package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Driver
import com.example.model.Order
import com.example.model.OrderStatus
import com.example.ui.components.CyberBadge
import com.example.ui.components.CyberButton
import com.example.ui.components.CyberCard
import com.example.ui.components.RadarMapVisualizer
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberCard
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberNight
import com.example.ui.theme.CyberSurfaceVariant
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CintropeUiState
import java.util.Locale

@Composable
fun LogisticsScreen(
    uiState: CintropeUiState,
    onAssignDriver: (String, String) -> Unit,
    onSimulateGps: (String) -> Unit,
    onUpdateStatus: (String, OrderStatus) -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberNight)
            .padding(14.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Logistics Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocalShipping,
                        contentDescription = null,
                        tint = CyberCyan,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "LOGÍSTICA & GPS TELEMETRÍA",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = "Control de Flota y Asignación de Despachos",
                    fontSize = 11.sp,
                    color = NeonGreen
                )
            }
            CyberBadge(text = "${uiState.orders.size} PEDIDOS", color = CyberCyan)
        }

        // Radar Map Viewport
        Text(
            text = "RADAR EN TIEMPO REAL // TELEMETRÍA MOTORIZADOS",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary,
            fontFamily = FontFamily.Monospace
        )
        RadarMapVisualizer(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        )

        // Fleet summary
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            uiState.drivers.forEach { driver ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(CyberCard)
                        .border(1.dp, if (driver.isAvailable) NeonGreen.copy(alpha = 0.5f) else CyberBorder, RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.TwoWheeler, contentDescription = null, tint = if (driver.isAvailable) NeonGreen else TextMuted, modifier = Modifier.size(16.dp))
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(if (driver.isAvailable) NeonGreen else Color(0xFFFF3B5C))
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = driver.name, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary, maxLines = 1)
                        Text(text = driver.vehicle, fontSize = 9.sp, color = TextMuted, maxLines = 1)
                    }
                }
            }
        }

        // Orders Tracking List
        Text(
            text = "ÓRDENES Y DESPACHOS ACTIVOS",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary,
            fontFamily = FontFamily.Monospace
        )

        if (uiState.orders.isEmpty()) {
            CyberCard {
                Text(
                    text = "No hay órdenes pendientes en este momento. Las ventas generadas en el POS aparecerán aquí.",
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
        } else {
            uiState.orders.forEach { order ->
                OrderLogisticsCard(
                    order = order,
                    drivers = uiState.drivers,
                    onAssignDriver = { driverId -> onAssignDriver(order.id, driverId) },
                    onSimulateGps = { onSimulateGps(order.id) },
                    onCompleteDelivery = { onUpdateStatus(order.id, OrderStatus.ENTREGADO) }
                )
            }
        }
    }
}

@Composable
fun OrderLogisticsCard(
    order: Order,
    drivers: List<Driver>,
    onAssignDriver: (String) -> Unit,
    onSimulateGps: () -> Unit,
    onCompleteDelivery: () -> Unit
) {
    var showDriverPicker by remember { mutableStateOf(false) }

    CyberCard(
        borderColor = when (order.status) {
            OrderStatus.ENTREGADO -> NeonGreen.copy(alpha = 0.4f)
            OrderStatus.EN_CAMINO -> CyberCyan
            else -> CyberBorder
        },
        backgroundColor = CyberSurfaceVariant
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = order.invoiceNumber,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonGreen,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Cliente: ${order.customerName} (${order.customerPhone})",
                        fontSize = 11.sp,
                        color = TextPrimary
                    )
                }
                CyberBadge(
                    text = order.status.display.uppercase(),
                    color = Color(order.status.colorHex)
                )
            }

            // Products summary
            Text(
                text = "Ítems: ${order.itemsSummary}",
                fontSize = 11.sp,
                color = TextSecondary,
                maxLines = 2
            )

            // Address & GPS Coords
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CyberNight, RoundedCornerShape(6.dp))
                    .border(1.dp, CyberBorder, RoundedCornerShape(6.dp))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.GpsFixed, contentDescription = null, tint = CyberCyan, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = order.destinationAddress, fontSize = 11.sp, color = TextPrimary)
                    Text(
                        text = "Lat: ${String.format(Locale.US, "%.5f", order.latitude)} | Lng: ${String.format(Locale.US, "%.5f", order.longitude)}",
                        fontSize = 9.sp,
                        color = TextMuted,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            // Driver assignment status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = TextMuted, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (order.driverName != null) "Motorizado: ${order.driverName}" else "Sin motorizado asignado",
                        fontSize = 11.sp,
                        color = if (order.driverName != null) CyberCyan else Color(0xFFFFB703),
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Text(
                    text = "$${String.format(Locale.US, "%.2f", order.totalAmount)}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black,
                    color = NeonGreen,
                    fontFamily = FontFamily.Monospace
                )
            }

            // Action Buttons depending on status
            when (order.status) {
                OrderStatus.EN_PREPARACION -> {
                    CyberButton(
                        text = "ASIGNAR A MOTORIZADO",
                        icon = Icons.Default.TwoWheeler,
                        onClick = { showDriverPicker = !showDriverPicker },
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = false
                    )
                }
                OrderStatus.ASIGNADO -> {
                    CyberButton(
                        text = "INICIAR RUTA GPS (EN CAMINO)",
                        icon = Icons.Default.Navigation,
                        onClick = onSimulateGps,
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = true
                    )
                }
                OrderStatus.EN_CAMINO -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CyberButton(
                            text = "SIMULAR AVANCE GPS",
                            onClick = onSimulateGps,
                            modifier = Modifier.weight(1f),
                            isPrimary = false
                        )
                        CyberButton(
                            text = "ENTREGADO",
                            icon = Icons.Default.CheckCircle,
                            onClick = onCompleteDelivery,
                            modifier = Modifier.weight(1f),
                            isPrimary = true
                        )
                    }
                }
                OrderStatus.ENTREGADO -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Despacho finalizado con éxito", fontSize = 11.sp, color = NeonGreen)
                    }
                }
            }

            // Driver Picker Dropdown list
            if (showDriverPicker) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CyberNight, RoundedCornerShape(8.dp))
                        .border(1.dp, CyberCyan, RoundedCornerShape(8.dp))
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = "Seleccione Repartidor Disponible:", fontSize = 11.sp, color = CyberCyan, fontWeight = FontWeight.Bold)
                    drivers.forEach { drv ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onAssignDriver(drv.id)
                                    showDriverPicker = false
                                }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "${drv.name} (${drv.vehicle})", fontSize = 11.sp, color = TextPrimary)
                            Text(text = if (drv.isAvailable) "Disponible" else "En ruta", fontSize = 10.sp, color = if (drv.isAvailable) NeonGreen else Color(0xFFFF3B5C))
                        }
                    }
                }
            }
        }
    }
}

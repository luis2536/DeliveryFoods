package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.NotificationType
import com.example.model.SmartNotification
import com.example.ui.components.CyberBadge
import com.example.ui.components.CyberButton
import com.example.ui.components.CyberCard
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberNight
import com.example.ui.theme.CyberSurfaceVariant
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CintropeUiState

@Composable
fun NotificationsScreen(
    uiState: CintropeUiState,
    onMarkAsRead: (String) -> Unit,
    onClearAll: () -> Unit,
    onTriggerTestAlert: () -> Unit
) {
    val context = LocalContext.current
    var selectedFilter by remember { mutableStateOf<NotificationType?>(null) }
    val scrollState = rememberScrollState()

    val filteredList = remember(uiState.notifications, selectedFilter) {
        if (selectedFilter == null) uiState.notifications
        else uiState.notifications.filter { it.type == selectedFilter }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberNight)
            .padding(14.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Notifications Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null,
                        tint = NeonGreen,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "NOTIFICACIONES & WHATSAPP",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = "Despacho Digital de Facturas & Alertas Push IA",
                    fontSize = 11.sp,
                    color = CyberCyan
                )
            }
            if (uiState.notifications.isNotEmpty()) {
                IconButton(onClick = onClearAll) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Limpiar Todo", tint = TextMuted)
                }
            }
        }

        // Quick WhatsApp Invoice Dispatch Simulator Card
        CyberCard(
            borderColor = NeonGreen.copy(alpha = 0.5f),
            backgroundColor = CyberSurfaceVariant
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Share, contentDescription = null, tint = NeonGreen)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "DESPACHO RÁPIDO WHATSAPP API",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = NeonGreen,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                    CyberBadge(text = "API REST 200 OK", color = NeonGreen)
                }

                Text(
                    text = "Envía la última factura digital generada directamente al WhatsApp del cliente con formato tributario e hipervínculo seguro.",
                    fontSize = 11.sp,
                    color = TextSecondary
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CyberButton(
                        text = "ENVIAR FACTURA WHATSAPP",
                        icon = Icons.Default.Send,
                        onClick = {
                            val lastOrder = uiState.orders.firstOrNull()
                            val msg = if (lastOrder != null) {
                                "¡Hola ${lastOrder.customerName}! Tu factura electrónica ${lastOrder.invoiceNumber} por $${String.format("%.2f", lastOrder.totalAmount)} ha sido emitida por Cintrope Enterprise. Estado: ${lastOrder.status.display}."
                            } else {
                                "Factura Cintrope AI Core generada. Gracias por su preferencia."
                            }
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data = Uri.parse("https://api.whatsapp.com/send?text=${Uri.encode(msg)}")
                            }
                            try {
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "WhatsApp simulado: Mensaje preparado", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.weight(1f),
                        isPrimary = true
                    )

                    CyberButton(
                        text = "SIMULAR EMAIL",
                        icon = Icons.Default.Email,
                        onClick = {
                            Toast.makeText(context, "Correo con factura PDF enviado al SMTP corporativo", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f),
                        isPrimary = false
                    )
                }
            }
        }

        // Notification Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val filters = listOf(
                null to "Todas",
                NotificationType.WHATSAPP_INVOICE to "WhatsApp",
                NotificationType.STOCK_CRITICAL to "Stock",
                NotificationType.SHIFT_REMINDER to "Caja"
            )
            filters.forEach { (type, label) ->
                val isSelected = selectedFilter == type
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) CyberCyan.copy(alpha = 0.2f) else CyberNight)
                        .border(1.dp, if (isSelected) CyberCyan else CyberBorder, RoundedCornerShape(8.dp))
                        .clickable { selectedFilter = type }
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) CyberCyan else TextSecondary
                    )
                }
            }
        }

        // Notifications List
        Text(
            text = "BANDEJA DE ALERTAS INTELIGENTES (${filteredList.size})",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary,
            fontFamily = FontFamily.Monospace
        )

        if (filteredList.isEmpty()) {
            CyberCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "🔔", fontSize = 32.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Sin notificaciones en esta categoría", fontSize = 12.sp, color = TextSecondary)
                }
            }
        } else {
            filteredList.forEach { notif ->
                NotificationItemCard(
                    notif = notif,
                    onMarkRead = { onMarkAsRead(notif.id) }
                )
            }
        }
    }
}

@Composable
fun NotificationItemCard(
    notif: SmartNotification,
    onMarkRead: () -> Unit
) {
    val borderColor = when (notif.type) {
        NotificationType.STOCK_CRITICAL -> Color(0xFFFF3B5C)
        NotificationType.WHATSAPP_INVOICE -> NeonGreen
        NotificationType.SHIFT_REMINDER -> CyberCyan
        else -> CyberBorder
    }

    val iconVector = when (notif.type) {
        NotificationType.STOCK_CRITICAL -> Icons.Default.Warning
        NotificationType.WHATSAPP_INVOICE -> Icons.Default.Share
        NotificationType.SHIFT_REMINDER -> Icons.Default.Notifications
        else -> Icons.Default.Email
    }

    CyberCard(
        borderColor = if (notif.isRead) CyberBorder else borderColor,
        backgroundColor = if (notif.isRead) CyberNight else CyberSurfaceVariant
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(borderColor.copy(alpha = 0.15f))
                        .border(1.dp, borderColor.copy(alpha = 0.5f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconVector,
                        contentDescription = null,
                        tint = borderColor,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = notif.title,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (notif.isRead) TextSecondary else TextPrimary
                        )
                        Text(
                            text = notif.timestamp,
                            fontSize = 10.sp,
                            color = TextMuted,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = notif.message,
                        fontSize = 11.sp,
                        color = if (notif.isRead) TextMuted else TextSecondary,
                        lineHeight = 15.sp
                    )
                }
            }

            if (!notif.isRead) {
                IconButton(onClick = onMarkRead, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.Check, contentDescription = "Leído", tint = CyberCyan, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

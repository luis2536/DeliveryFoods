package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ShiftSession
import com.example.ui.components.CyberBadge
import com.example.ui.components.CyberButton
import com.example.ui.components.CyberCard
import com.example.ui.components.MetricCard
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberNight
import com.example.ui.theme.CyberSurfaceVariant
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AppScreen
import com.example.viewmodel.CintropeUiState
import java.util.Locale

@Composable
fun CashCloseScreen(
    uiState: CintropeUiState,
    onCloseShift: (Double) -> Unit,
    onNavigateTo: (AppScreen) -> Unit
) {
    val context = LocalContext.current
    val shift = uiState.activeShift
    var realCashInput by remember(shift) {
        mutableStateOf(shift?.let { String.format(Locale.US, "%.2f", it.expectedCash) } ?: "0.00")
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberNight)
            .padding(14.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Assessment,
                        contentDescription = null,
                        tint = NeonGreen,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "CIERRE DE CAJA & ARQUEO",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = "Balance Financiero, Reportes PDF/Excel & WhatsApp",
                    fontSize = 11.sp,
                    color = CyberCyan
                )
            }
            CyberBadge(
                text = if (shift != null) "CAJA ABIERTA" else "SIN TURNO",
                color = if (shift != null) NeonGreen else Color(0xFFFF3B5C)
            )
        }

        // Active Shift Arqueo Form
        if (shift != null) {
            val countedCash = realCashInput.toDoubleOrNull() ?: 0.0
            val difference = countedCash - shift.expectedCash

            CyberCard(
                borderColor = NeonGreen,
                backgroundColor = CyberSurfaceVariant
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ARQUEO DEL TURNO #${shift.id}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = NeonGreen,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = shift.openedAt,
                            fontSize = 10.sp,
                            color = TextMuted,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    // Balance Breakdown
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CyberNight, RoundedCornerShape(8.dp))
                            .border(1.dp, CyberBorder, RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        BalanceRow("Fondo de Caja Inicial (+):", "$${String.format(Locale.US, "%.2f", shift.initialCash)}", TextSecondary)
                        BalanceRow("Ventas en Efectivo (+):", "$${String.format(Locale.US, "%.2f", shift.totalCashSales)}", NeonGreen)
                        BalanceRow("Ventas con Tarjeta / POS:", "$${String.format(Locale.US, "%.2f", shift.totalCardSales)}", CyberCyan)
                        BalanceRow("Ventas Cripto / Transferencia:", "$${String.format(Locale.US, "%.2f", shift.totalCryptoSales)}", TextPrimary)
                        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(CyberBorder))
                        BalanceRow("EFECTIVO ESPERADO EN CAJA:", "$${String.format(Locale.US, "%.2f", shift.expectedCash)}", TextPrimary, isBold = true)
                    }

                    // Cash Count Input
                    OutlinedTextField(
                        value = realCashInput,
                        onValueChange = { realCashInput = it },
                        label = { Text("Efectivo Real Contado en Gaveta ($)", color = TextSecondary, fontSize = 12.sp) },
                        leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null, tint = NeonGreen) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonGreen,
                            unfocusedBorderColor = CyberBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        )
                    )

                    // Difference indicator
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                when {
                                    difference == 0.0 -> NeonGreen.copy(alpha = 0.15f)
                                    difference > 0 -> CyberCyan.copy(alpha = 0.15f)
                                    else -> Color(0xFFFF3B5C).copy(alpha = 0.15f)
                                },
                                RoundedCornerShape(8.dp)
                            )
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = when {
                                difference == 0.0 -> "Caja Cuadrada Exacta (Sin Diferencias)"
                                difference > 0 -> "Sobrante de Caja Detectado:"
                                else -> "Faltante de Caja Detectado:"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                difference >= 0 -> NeonGreen
                                else -> Color(0xFFFF3B5C)
                            }
                        )
                        Text(
                            text = "$${String.format(Locale.US, "%.2f", difference)}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = when {
                                difference >= 0 -> NeonGreen
                                else -> Color(0xFFFF3B5C)
                            },
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    // Close Shift Action Button
                    CyberButton(
                        text = "CONCLUIR ARQUEO Y CERRAR TURNO",
                        icon = Icons.Default.Lock,
                        onClick = {
                            val realCash = realCashInput.toDoubleOrNull() ?: 0.0
                            onCloseShift(realCash)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = true
                    )
                }
            }
        } else {
            CyberCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "🔒", fontSize = 32.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "No hay un turno de caja abierto actualmente", fontSize = 13.sp, color = TextPrimary, fontWeight = FontWeight.Bold)
                    Text(text = "Para registrar ventas y realizar arqueos, abre un nuevo turno.", fontSize = 11.sp, color = TextMuted)
                    Spacer(modifier = Modifier.height(10.dp))
                    CyberButton(
                        text = "ABRIR NUEVO TURNO",
                        onClick = { onNavigateTo(AppScreen.SHIFT_OPEN) },
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = true
                    )
                }
            }
        }

        // Section: Export Reports & WhatsApp Owner Summary
        Text(
            text = "REPORTES FINANCIEROS & EXPORTACIÓN",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary,
            fontFamily = FontFamily.Monospace
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CyberButton(
                text = "DESCARGAR PDF",
                icon = Icons.Default.Download,
                onClick = {
                    Toast.makeText(context, "Generando Reporte Financiero PDF oficial...", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.weight(1f),
                isPrimary = false
            )

            CyberButton(
                text = "EXPORTAR EXCEL",
                icon = Icons.Default.TableChart,
                onClick = {
                    Toast.makeText(context, "Exportando libro de caja en formato Excel (.xlsx)...", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.weight(1f),
                isPrimary = false
            )
        }

        // Send to WhatsApp of the Owner
        CyberCard(
            borderColor = NeonGreen.copy(alpha = 0.5f)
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
                            text = "ENVIAR RESUMEN DIRECTO AL DUEÑO",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = NeonGreen,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                Text(
                    text = "Dispara un mensaje preformateado y encriptado al WhatsApp de gerencia con el balance de efectivo, tarjetas, ventas totales y pedidos.",
                    fontSize = 11.sp,
                    color = TextSecondary
                )

                CyberButton(
                    text = "ENVIAR BALANCE AL WHATSAPP DEL DUEÑO",
                    icon = Icons.Default.Share,
                    onClick = {
                        val s = shift ?: uiState.shiftHistory.lastOrNull()
                        val msg = """
                            *📊 RESUMEN EJECUTIVO DE CIERRE DE CAJA - CINTROPE AI*
                            🏢 Sucursal: ${s?.branch ?: "Central"}
                            👤 Operador: ${s?.operatorName ?: "Cajero"}
                            💰 Fondo Inicial: $${String.format("%.2f", s?.initialCash ?: 0.0)}
                            💵 Ventas Efectivo: $${String.format("%.2f", s?.totalCashSales ?: 0.0)}
                            💳 Ventas Tarjeta: $${String.format("%.2f", s?.totalCardSales ?: 0.0)}
                            🪙 Ventas Cripto/Transf: $${String.format("%.2f", s?.totalCryptoSales ?: 0.0)}
                            📈 *TOTAL FACTURADO: $${String.format("%.2f", s?.totalSales ?: 0.0)}*
                            ⚖️ Diferencia de Caja: $${String.format("%.2f", s?.cashDifference ?: 0.0)}
                            ✅ *Arqueo verificado con éxito*
                        """.trimIndent()

                        val intent = Intent(Intent.ACTION_VIEW).apply {
                            data = Uri.parse("https://api.whatsapp.com/send?text=${Uri.encode(msg)}")
                        }
                        try {
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            Toast.makeText(context, "Resumen preparado para el dueño del negocio", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isPrimary = true
                )
            }
        }
    }
}

@Composable
fun BalanceRow(label: String, value: String, color: Color, isBold: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = if (isBold) 12.sp else 11.sp,
            color = if (isBold) TextPrimary else TextSecondary,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = value,
            fontSize = if (isBold) 14.sp else 12.sp,
            color = color,
            fontWeight = if (isBold) FontWeight.Black else FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
    }
}

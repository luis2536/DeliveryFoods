package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Storefront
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import com.example.viewmodel.AppScreen
import com.example.viewmodel.CintropeUiState
import java.util.Locale

@Composable
fun ShiftOpenScreen(
    uiState: CintropeUiState,
    onOpenShift: (String, String, Double) -> Unit,
    onNavigateTo: (AppScreen) -> Unit
) {
    var operatorName by remember { mutableStateOf(uiState.activeShift?.operatorName ?: "Carlos R. Mendez") }
    var branchName by remember { mutableStateOf(uiState.activeShift?.branch ?: "Sede Central CyberHub #01") }
    var initialCashText by remember { mutableStateOf(uiState.activeShift?.initialCash?.toString() ?: "150.00") }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberNight)
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Module Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "MÓDULO 03 // APERTURA DE TURNO",
                    fontSize = 11.sp,
                    color = NeonGreen,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Control de Caja & Turnos",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            CyberBadge(
                text = if (uiState.activeShift != null) "TURNO EN CURSO" else "CAJA CERRADA",
                color = if (uiState.activeShift != null) NeonGreen else Color(0xFFFF3B5C)
            )
        }

        // Active Shift Card if exists
        uiState.activeShift?.let { shift ->
            CyberCard(
                borderColor = NeonGreen,
                backgroundColor = CyberSurfaceVariant
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TURNO ACTIVO REGISTRADO",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = NeonGreen,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = "#${shift.id}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyberCyan,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Operador", fontSize = 11.sp, color = TextMuted)
                            Text(text = shift.operatorName, fontSize = 14.sp, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Fondo Inicial", fontSize = 11.sp, color = TextMuted)
                            Text(
                                text = "$${String.format(Locale.US, "%.2f", shift.initialCash)}",
                                fontSize = 14.sp,
                                color = NeonGreen,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Sucursal", fontSize = 11.sp, color = TextMuted)
                            Text(text = shift.branch, fontSize = 13.sp, color = TextPrimary)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Hora Apertura", fontSize = 11.sp, color = TextMuted)
                            Text(text = shift.openedAt, fontSize = 12.sp, color = TextSecondary, fontFamily = FontFamily.Monospace)
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    CyberButton(
                        text = "IR AL POS CON ESTE TURNO",
                        onClick = { onNavigateTo(AppScreen.POS) },
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = true
                    )
                }
            }
        }

        // New Shift Registration Form
        CyberCard(
            borderColor = CyberBorder
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(
                    text = "REGISTRAR NUEVA APERTURA DE TURNO",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = CyberCyan,
                    fontFamily = FontFamily.Monospace
                )

                OutlinedTextField(
                    value = operatorName,
                    onValueChange = { operatorName = it },
                    label = { Text("Nombre del Operador / Cajero", color = TextSecondary) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = CyberCyan) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonGreen,
                        unfocusedBorderColor = CyberBorder,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                OutlinedTextField(
                    value = branchName,
                    onValueChange = { branchName = it },
                    label = { Text("Sucursal / Terminal", color = TextSecondary) },
                    leadingIcon = { Icon(Icons.Default.Storefront, contentDescription = null, tint = CyberCyan) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonGreen,
                        unfocusedBorderColor = CyberBorder,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                OutlinedTextField(
                    value = initialCashText,
                    onValueChange = { initialCashText = it },
                    label = { Text("Fondo de Caja Inicial en Efectivo ($)", color = TextSecondary) },
                    leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null, tint = NeonGreen) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonGreen,
                        unfocusedBorderColor = CyberBorder,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                CyberButton(
                    text = "ABRIR TURNO Y GENERAR ID ÚNICO",
                    icon = Icons.Default.LockOpen,
                    onClick = {
                        val cash = initialCashText.toDoubleOrNull() ?: 0.0
                        onOpenShift(operatorName, branchName, cash)
                        onNavigateTo(AppScreen.POS)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isPrimary = true
                )
            }
        }

        // Info box about shift compliance
        CyberCard(
            borderColor = CyberBorder.copy(alpha = 0.5f)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "REGLA DE CONFORMIDAD FISCAL",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "La apertura de turno genera un sello criptográfico en la base de datos local y sincronizada con el backend SaaS. Todo movimiento de ventas queda amarrado al ID generado.",
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }
        }
    }
}

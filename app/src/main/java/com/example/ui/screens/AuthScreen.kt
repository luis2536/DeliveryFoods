package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CommercialSector
import com.example.model.UserRole
import com.example.ui.components.CyberBadge
import com.example.ui.components.CyberButton
import com.example.ui.components.CyberCard
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberCard
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberNight
import com.example.ui.theme.CyberSurfaceVariant
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AppScreen
import com.example.viewmodel.CintropeUiState

@Composable
fun AuthScreen(
    uiState: CintropeUiState,
    onSelectRole: (UserRole) -> Unit,
    onSelectSector: (CommercialSector) -> Unit,
    onNavigateTo: (AppScreen) -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberNight)
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Branding Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CyberCard)
                    .border(1.dp, NeonGreen, RoundedCornerShape(12.dp))
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.cintrope_logo),
                    contentDescription = "Cintrope Logo",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "CINTROPE ",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "AI CORE",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = NeonGreen,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = "Enterprise SaaS Multi-Tenant Platform",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
        }

        // Active Tenant Status Banner
        CyberCard(
            borderColor = NeonGreen.copy(alpha = 0.5f),
            backgroundColor = CyberSurfaceVariant
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "TENANT ACTIVO // INSTANCIA NUBE",
                        fontSize = 10.sp,
                        color = NeonGreen,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "corp-cintrope-prod-01.saas",
                        fontSize = 14.sp,
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                CyberBadge(text = "AES-256 OK", color = NeonGreen)
            }
        }

        // Section 1: Role Selector
        Text(
            text = "1. SELECCIONAR ROL DE SEGURIDAD",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CyberCyan,
            fontFamily = FontFamily.Monospace
        )

        UserRole.values().forEach { role ->
            val isSelected = uiState.currentRole == role
            Card(
                onClick = { onSelectRole(role) },
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) CyberSurfaceVariant else CyberCard
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) NeonGreen else CyberBorder,
                        shape = RoundedCornerShape(10.dp)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = role.label,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) NeonGreen else TextPrimary
                            )
                            if (isSelected) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = NeonGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = when (role) {
                                UserRole.ADMIN_GENERAL -> "Acceso total: Cierre de caja, IA Estratégica, Reportes & EULA"
                                UserRole.OPERADOR_CAJERO -> "Punto de venta táctil, arqueos y cobro multipago"
                                UserRole.REPARTIDOR_GPS -> "Telemetría en ruta, radar GPS y confirmación de entrega"
                                UserRole.CLIENTE_FINAL -> "Catálogo universal, estado de pedido y facturación WhatsApp"
                            },
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Section 2: Commercial Sector Selector
        Text(
            text = "2. SECTOR COMERCIAL DINÁMICO (MULTI-VERTICAL)",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CyberCyan,
            fontFamily = FontFamily.Monospace
        )

        CommercialSector.values().forEach { sector ->
            val isSelected = uiState.currentSector == sector
            Card(
                onClick = { onSelectSector(sector) },
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) CyberSurfaceVariant else CyberCard
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) CyberCyan else CyberBorder,
                        shape = RoundedCornerShape(10.dp)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = sector.iconEmoji, fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = sector.title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) CyberCyan else TextPrimary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "IVA Configurable: ${(sector.taxRate * 100).toInt()}% | Catálogo Inteligente",
                                fontSize = 11.sp,
                                color = TextMuted
                            )
                        }
                    }
                    if (isSelected) {
                        CyberBadge(text = "ACTIVO", color = CyberCyan)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Quick Entry Buttons
        CyberButton(
            text = "ENTRAR AL POS TÁCTIL",
            onClick = { onNavigateTo(AppScreen.POS) },
            modifier = Modifier.fillMaxWidth(),
            isPrimary = true
        )

        CyberButton(
            text = "VER AGENTE IA CORE",
            onClick = { onNavigateTo(AppScreen.AI_CORE) },
            modifier = Modifier.fillMaxWidth(),
            isPrimary = false
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

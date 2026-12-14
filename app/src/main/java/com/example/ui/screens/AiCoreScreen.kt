package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AiInsight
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
fun AiCoreScreen(
    uiState: CintropeUiState,
    onRequestUpsell: (String) -> Unit,
    onRequestMarketing: (String) -> Unit,
    onRequestExecutiveSummary: () -> Unit
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(0) } // 0: Upsell, 1: Marketing, 2: Executive

    var chatInput by remember { mutableStateOf("Cliente pregunta por combos con bebida para cena en grupo") }
    var marketingGoal by remember { mutableStateOf("Promoción especial de fin de semana para elevar ticket promedio vía WhatsApp") }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberNight)
            .padding(14.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // AI Core Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = null,
                        tint = NeonGreen,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "CINTROPE IA CORE",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = "Motor Cognitivo & Agente Autónomo",
                    fontSize = 11.sp,
                    color = CyberCyan
                )
            }
            CyberBadge(text = "ONLINE // LLM READY", color = NeonGreen)
        }

        // Subtabs: Upselling, Marketing, Executive
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val tabs = listOf("a) Upselling", "b) Marketing", "c) Resumen Ejecutivo")
            tabs.forEachIndexed { index, title ->
                val isSelected = selectedTab == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) NeonGreen.copy(alpha = 0.2f) else CyberSurfaceVariant)
                        .border(1.dp, if (isSelected) NeonGreen else CyberBorder, RoundedCornerShape(8.dp))
                        .clickable { selectedTab = index }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) NeonGreen else TextSecondary,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        // Processing Indicator
        if (uiState.isAiProcessing) {
            CyberCard(
                borderColor = CyberCyan,
                backgroundColor = CyberSurfaceVariant
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = NeonGreen,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "El Agente IA está procesando los datos contextuales...",
                        color = CyberCyan,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        // Tab Content
        when (selectedTab) {
            0 -> {
                // Upselling & Cross-selling Tab
                CyberCard(borderColor = CyberBorder) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.ShoppingBag, contentDescription = null, tint = NeonGreen)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ANÁLISIS DE INTENCIÓN DE COMPRA & UPSELL",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        Text(
                            text = "Sector actual: ${uiState.currentSector.title}. Carrito: ${uiState.cartItemsCount} artículos.",
                            fontSize = 11.sp,
                            color = TextMuted
                        )

                        OutlinedTextField(
                            value = chatInput,
                            onValueChange = { chatInput = it },
                            label = { Text("Conversación o Intención del Cliente", color = TextSecondary, fontSize = 11.sp) },
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonGreen,
                                unfocusedBorderColor = CyberBorder,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary
                            )
                        )

                        CyberButton(
                            text = "DETECTAR INTENCIÓN Y GENERAR PITCH",
                            icon = Icons.Default.AutoAwesome,
                            onClick = { onRequestUpsell(chatInput) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = !uiState.isAiProcessing
                        )
                    }
                }
            }
            1 -> {
                // Marketing & Copies Tab
                CyberCard(borderColor = CyberBorder) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Campaign, contentDescription = null, tint = CyberCyan)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "GENERADOR DE ESTRATEGIAS Y COPYS",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        Text(
                            text = "Genera mensajes de WhatsApp masivo, posts para redes sociales y argumentos de venta.",
                            fontSize = 11.sp,
                            color = TextMuted
                        )

                        OutlinedTextField(
                            value = marketingGoal,
                            onValueChange = { marketingGoal = it },
                            label = { Text("Objetivo de Campaña / Promoción", color = TextSecondary, fontSize = 11.sp) },
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = CyberCyan,
                                unfocusedBorderColor = CyberBorder,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary
                            )
                        )

                        CyberButton(
                            text = "GENERAR ESTRATEGIAS Y COPYS",
                            icon = Icons.Default.AutoAwesome,
                            onClick = { onRequestMarketing(marketingGoal) },
                            modifier = Modifier.fillMaxWidth(),
                            isPrimary = false,
                            enabled = !uiState.isAiProcessing
                        )
                    }
                }
            }
            2 -> {
                // Executive Daily Summary Tab
                CyberCard(borderColor = CyberBorder) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Insights, contentDescription = null, tint = NeonGreen)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "RESUMEN EJECUTIVO DIARIO DE OPERACIONES",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        Text(
                            text = "Consolida ventas del turno, tickets promedio, inventario crítico y diagnósticos de rentabilidad con un clic.",
                            fontSize = 11.sp,
                            color = TextMuted
                        )

                        CyberButton(
                            text = "REDACTAR RESUMEN EJECUTIVO AHORA",
                            icon = Icons.Default.AutoAwesome,
                            onClick = { onRequestExecutiveSummary() },
                            modifier = Modifier.fillMaxWidth(),
                            isPrimary = true,
                            enabled = !uiState.isAiProcessing
                        )
                    }
                }
            }
        }

        // Section Title: AI Output History
        Text(
            text = "RESPUESTAS GENERADAS POR EL AGENTE IA (${uiState.aiInsights.size})",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary,
            fontFamily = FontFamily.Monospace
        )

        if (uiState.aiInsights.isEmpty()) {
            CyberCard(
                borderColor = CyberBorder.copy(alpha = 0.5f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "⚡", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Aún no se han generado recomendaciones.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                    Text(
                        text = "Presiona cualquiera de los botones de arriba para activar la IA.",
                        fontSize = 10.sp,
                        color = TextMuted
                    )
                }
            }
        } else {
            uiState.aiInsights.forEach { insight ->
                AiInsightCard(
                    insight = insight,
                    onCopy = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Cintrope AI Output", insight.response)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(context, "Copiado al portapapeles", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}

@Composable
fun AiInsightCard(
    insight: AiInsight,
    onCopy: () -> Unit
) {
    CyberCard(
        borderColor = when (insight.category) {
            "Upselling" -> NeonGreen.copy(alpha = 0.5f)
            "Marketing" -> CyberCyan.copy(alpha = 0.5f)
            else -> NeonGreen
        },
        backgroundColor = CyberSurfaceVariant
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CyberBadge(
                        text = insight.category.uppercase(),
                        color = when (insight.category) {
                            "Upselling" -> NeonGreen
                            "Marketing" -> CyberCyan
                            else -> NeonGreen
                        }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = insight.timestamp,
                        fontSize = 10.sp,
                        color = TextMuted,
                        fontFamily = FontFamily.Monospace
                    )
                }
                IconButton(onClick = onCopy, modifier = Modifier.size(24.dp)) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "Copiar",
                        tint = CyberCyan,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Text(
                text = insight.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(6.dp))
                    .background(CyberNight)
                    .border(1.dp, CyberBorder, RoundedCornerShape(6.dp))
                    .padding(10.dp)
            ) {
                Text(
                    text = insight.response,
                    fontSize = 11.sp,
                    color = TextSecondary,
                    lineHeight = 16.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

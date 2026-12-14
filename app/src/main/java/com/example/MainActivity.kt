package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CyberBadge
import com.example.ui.screens.AiCoreScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CashCloseScreen
import com.example.ui.screens.ComplianceScreen
import com.example.ui.screens.LogisticsScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.PosScreen
import com.example.ui.screens.ShiftOpenScreen
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberCard
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberNight
import com.example.ui.theme.CyberSurface
import com.example.ui.theme.CyberSurfaceVariant
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextOnNeon
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AppScreen
import com.example.viewmodel.CintropeViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: CintropeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val uiState by viewModel.uiState.collectAsState()
                val snackbarHostState = remember { SnackbarHostState() }

                LaunchedEffect(uiState.statusMessage) {
                    uiState.statusMessage?.let {
                        snackbarHostState.showSnackbar(it)
                        viewModel.dismissStatusMessage()
                    }
                }

                // Handle system back navigation
                BackHandler(enabled = uiState.currentScreen != AppScreen.POS) {
                    viewModel.navigateTo(AppScreen.POS)
                }

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(CyberNight),
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    topBar = {
                        TopCyberStatusBar(
                            shiftId = uiState.activeShift?.id,
                            sectorEmoji = uiState.currentSector.iconEmoji,
                            sectorTitle = uiState.currentSector.title,
                            roleLabel = uiState.currentRole.label,
                            roleColor = Color(uiState.currentRole.badgeColorHex),
                            onSectorClick = { viewModel.navigateTo(AppScreen.AUTH) },
                            onRoleClick = { viewModel.navigateTo(AppScreen.AUTH) },
                            onShiftClick = { viewModel.navigateTo(AppScreen.SHIFT_OPEN) }
                        )
                    },
                    bottomBar = {
                        CyberBottomNav(
                            currentScreen = uiState.currentScreen,
                            unreadCount = uiState.unreadNotificationsCount,
                            onSelectScreen = { viewModel.navigateTo(it) }
                        )
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .background(CyberNight)
                    ) {
                        when (uiState.currentScreen) {
                            AppScreen.AUTH -> AuthScreen(
                                uiState = uiState,
                                onSelectRole = { viewModel.setUserRole(it) },
                                onSelectSector = { viewModel.setCommercialSector(it) },
                                onNavigateTo = { viewModel.navigateTo(it) }
                            )
                            AppScreen.SHIFT_OPEN -> ShiftOpenScreen(
                                uiState = uiState,
                                onOpenShift = { op, branch, cash -> viewModel.openShift(op, branch, cash) },
                                onNavigateTo = { viewModel.navigateTo(it) }
                            )
                            AppScreen.POS -> PosScreen(
                                uiState = uiState,
                                onAddToCart = { viewModel.addToCart(it) },
                                onUpdateQuantity = { id, delta -> viewModel.updateCartItemQuantity(id, delta) },
                                onClearCart = { viewModel.clearCart() },
                                onCheckout = { method, name, phone, address, isDelivery ->
                                    viewModel.checkout(method, name, phone, address, isDelivery)
                                },
                                onSearchQueryChange = { viewModel.setSearchQuery(it) },
                                onCategoryChange = { viewModel.setSelectedCategory(it) },
                                onTaxRateChange = { viewModel.setTaxRate(it) },
                                onNavigateTo = { viewModel.navigateTo(it) }
                            )
                            AppScreen.AI_CORE -> AiCoreScreen(
                                uiState = uiState,
                                onRequestUpsell = { viewModel.requestAiUpsell(it) },
                                onRequestMarketing = { viewModel.requestAiMarketing(it) },
                                onRequestExecutiveSummary = { viewModel.requestAiExecutiveSummary() }
                            )
                            AppScreen.LOGISTICS -> LogisticsScreen(
                                uiState = uiState,
                                onAssignDriver = { orderId, driverId -> viewModel.assignDriver(orderId, driverId) },
                                onSimulateGps = { viewModel.simulateGpsAdvance(it) },
                                onUpdateStatus = { orderId, status -> viewModel.updateOrderStatus(orderId, status) }
                            )
                            AppScreen.NOTIFICATIONS -> NotificationsScreen(
                                uiState = uiState,
                                onMarkAsRead = { viewModel.markNotificationAsRead(it) },
                                onClearAll = { viewModel.clearAllNotifications() },
                                onTriggerTestAlert = {
                                    viewModel.addNotification(
                                        title = "Alerta de Prueba",
                                        message = "Notificación manual del sistema",
                                        type = com.example.model.NotificationType.SYSTEM_AI
                                    )
                                }
                            )
                            AppScreen.CASH_CLOSE -> CashCloseScreen(
                                uiState = uiState,
                                onCloseShift = { viewModel.closeShift(it) },
                                onNavigateTo = { viewModel.navigateTo(it) }
                            )
                            AppScreen.COMPLIANCE -> ComplianceScreen(
                                uiState = uiState
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TopCyberStatusBar(
    shiftId: String?,
    sectorEmoji: String,
    sectorTitle: String,
    roleLabel: String,
    roleColor: Color,
    onSectorClick: () -> Unit,
    onRoleClick: () -> Unit,
    onShiftClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(CyberSurface)
            .statusBarsPadding()
            .border(width = 0.5.dp, color = CyberBorder)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Brand Logo & Shift ID
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onShiftClick() }
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(CyberNight)
                        .border(1.dp, NeonGreen, RoundedCornerShape(8.dp))
                        .padding(2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.cintrope_logo),
                        contentDescription = "Cintrope Logo",
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(
                        text = "CINTROPE AI",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = if (shiftId != null) "#$shiftId" else "CAJA CERRADA",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (shiftId != null) NeonGreen else Color(0xFFFF3B5C),
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            // Quick Badges: Sector & Role
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Sector Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(CyberNight)
                        .border(1.dp, CyberCyan.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                        .clickable { onSectorClick() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = sectorEmoji, fontSize = 11.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = sectorTitle.split("/").first().trim().uppercase(),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyberCyan,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                // Role Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(CyberNight)
                        .border(1.dp, roleColor.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                        .clickable { onRoleClick() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = roleLabel.split("/").first().trim().uppercase(),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = roleColor,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}

@Composable
fun CyberBottomNav(
    currentScreen: AppScreen,
    unreadCount: Int,
    onSelectScreen: (AppScreen) -> Unit
) {
    var showMoreMenu by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(CyberSurface)
    ) {
        // Expandable More Menu
        if (showMoreMenu) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CyberSurfaceVariant)
                    .border(1.dp, CyberBorder)
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    MoreMenuItem("Roles & Tenant", Icons.Default.Lock, currentScreen == AppScreen.AUTH) {
                        onSelectScreen(AppScreen.AUTH)
                        showMoreMenu = false
                    }
                    MoreMenuItem("Apertura Caja", Icons.Default.Storefront, currentScreen == AppScreen.SHIFT_OPEN) {
                        onSelectScreen(AppScreen.SHIFT_OPEN)
                        showMoreMenu = false
                    }
                    MoreMenuItem("Cierre & Balance", Icons.Default.Analytics, currentScreen == AppScreen.CASH_CLOSE) {
                        onSelectScreen(AppScreen.CASH_CLOSE)
                        showMoreMenu = false
                    }
                    MoreMenuItem("Legal & EULA", Icons.Default.Gavel, currentScreen == AppScreen.COMPLIANCE) {
                        onSelectScreen(AppScreen.COMPLIANCE)
                        showMoreMenu = false
                    }
                }
            }
        }

        // Primary Bottom Navigation Bar
        NavigationBar(
            containerColor = CyberSurface,
            contentColor = TextPrimary,
            modifier = Modifier
                .border(0.5.dp, CyberBorder)
                .windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            // 1. POS Táctil
            NavigationBarItem(
                selected = currentScreen == AppScreen.POS,
                onClick = {
                    showMoreMenu = false
                    onSelectScreen(AppScreen.POS)
                },
                icon = { Icon(Icons.Default.PointOfSale, contentDescription = "POS") },
                label = { Text("POS", fontSize = 10.sp, fontFamily = FontFamily.Monospace) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TextOnNeon,
                    indicatorColor = NeonGreen,
                    unselectedIconColor = TextSecondary,
                    selectedTextColor = NeonGreen,
                    unselectedTextColor = TextMuted
                )
            )

            // 2. IA Core
            NavigationBarItem(
                selected = currentScreen == AppScreen.AI_CORE,
                onClick = {
                    showMoreMenu = false
                    onSelectScreen(AppScreen.AI_CORE)
                },
                icon = { Icon(Icons.Default.Psychology, contentDescription = "IA Core") },
                label = { Text("IA Core", fontSize = 10.sp, fontFamily = FontFamily.Monospace) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TextOnNeon,
                    indicatorColor = NeonGreen,
                    unselectedIconColor = TextSecondary,
                    selectedTextColor = NeonGreen,
                    unselectedTextColor = TextMuted
                )
            )

            // 3. Logística
            NavigationBarItem(
                selected = currentScreen == AppScreen.LOGISTICS,
                onClick = {
                    showMoreMenu = false
                    onSelectScreen(AppScreen.LOGISTICS)
                },
                icon = { Icon(Icons.Default.LocalShipping, contentDescription = "Logística") },
                label = { Text("Logística", fontSize = 10.sp, fontFamily = FontFamily.Monospace) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TextOnNeon,
                    indicatorColor = NeonGreen,
                    unselectedIconColor = TextSecondary,
                    selectedTextColor = NeonGreen,
                    unselectedTextColor = TextMuted
                )
            )

            // 4. Notificaciones
            NavigationBarItem(
                selected = currentScreen == AppScreen.NOTIFICATIONS,
                onClick = {
                    showMoreMenu = false
                    onSelectScreen(AppScreen.NOTIFICATIONS)
                },
                icon = {
                    if (unreadCount > 0) {
                        BadgedBox(
                            badge = {
                                Box(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFF3B5C)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$unreadCount",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        ) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notificaciones")
                        }
                    } else {
                        Icon(Icons.Default.Notifications, contentDescription = "Notificaciones")
                    }
                },
                label = { Text("Alertas", fontSize = 10.sp, fontFamily = FontFamily.Monospace) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TextOnNeon,
                    indicatorColor = NeonGreen,
                    unselectedIconColor = TextSecondary,
                    selectedTextColor = NeonGreen,
                    unselectedTextColor = TextMuted
                )
            )

            // 5. Más Módulos
            NavigationBarItem(
                selected = showMoreMenu || currentScreen in listOf(AppScreen.AUTH, AppScreen.SHIFT_OPEN, AppScreen.CASH_CLOSE, AppScreen.COMPLIANCE),
                onClick = { showMoreMenu = !showMoreMenu },
                icon = { Icon(Icons.Default.MoreHoriz, contentDescription = "Más Módulos") },
                label = { Text("Módulos", fontSize = 10.sp, fontFamily = FontFamily.Monospace) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TextOnNeon,
                    indicatorColor = CyberCyan,
                    unselectedIconColor = TextSecondary,
                    selectedTextColor = CyberCyan,
                    unselectedTextColor = TextMuted
                )
            )
        }
    }
}

@Composable
fun MoreMenuItem(
    title: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (isSelected) NeonGreen.copy(alpha = 0.2f) else CyberNight)
                .border(1.dp, if (isSelected) NeonGreen else CyberBorder, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) NeonGreen else CyberCyan,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            fontSize = 10.sp,
            color = if (isSelected) NeonGreen else TextSecondary,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

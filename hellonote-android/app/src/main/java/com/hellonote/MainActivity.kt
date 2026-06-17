package com.hellonote

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.hellonote.billing.BillingManager
import com.hellonote.data.AppDatabase
import com.hellonote.data.UserPrefsDataStore
import com.hellonote.navigation.*
import com.hellonote.service.HelloNoteService
import com.hellonote.ui.history.HistoryScreen
import com.hellonote.ui.onboarding.OnboardingScreen
import com.hellonote.ui.premium.PremiumScreen
import com.hellonote.ui.settings.OverlayCustomizationScreen
import com.hellonote.ui.settings.SettingsScreen
import com.hellonote.ui.templates.TemplatesScreen
import com.hellonote.ui.theme.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloNoteTheme {
                HelloNoteRoot()
            }
        }
    }
}

@Composable
private fun HelloNoteRoot() {
    val context = LocalContext.current
    val app = context.applicationContext as HelloNoteApp
    val prefs = remember { app.prefs }
    val db = remember { app.db }
    val billing = remember { app.billingManager }
    val scope = rememberCoroutineScope()

    val onboardingDone by prefs.onboardingDone.collectAsStateWithLifecycle(false)
    val isPremium by billing.isPremium.collectAsStateWithLifecycle(false)
    val serviceEnabled by prefs.serviceEnabled.collectAsStateWithLifecycle(true)
    val activeTemplateId by prefs.activeTemplateId.collectAsStateWithLifecycle("meeting")
    val overlayAlpha by prefs.overlayAlpha.collectAsStateWithLifecycle(0.75f)
    val overlayTextSize by prefs.overlayTextSize.collectAsStateWithLifecycle(14f)
    val overlayPosition by prefs.overlayPosition.collectAsStateWithLifecycle("TOP_RIGHT")
    val overlayDark by prefs.overlayThemeDark.collectAsStateWithLifecycle(true)

    val templates by db.templateDao().getAll().collectAsStateWithLifecycle(emptyList())
    val summaries by db.summaryDao().getAll().collectAsStateWithLifecycle(emptyList())

    val navController = rememberNavController()
    val bottomNavController = rememberNavController()

    NavHost(navController = navController, startDestination = if (onboardingDone) Screen.Home.route else Screen.Onboarding.route) {

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onComplete = {
                    scope.launch { prefs.setOnboardingDone(true) }
                    context.startForegroundService(Intent(context, HelloNoteService::class.java))
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScaffold(
                navController = bottomNavController,
                isPremium = isPremium,
                serviceEnabled = serviceEnabled,
                activeTemplateId = activeTemplateId,
                templates = templates,
                summaries = summaries,
                overlayAlpha = overlayAlpha,
                overlayTextSize = overlayTextSize,
                overlayPosition = overlayPosition,
                overlayDark = overlayDark,
                onToggleService = { enabled ->
                    scope.launch { prefs.setServiceEnabled(enabled) }
                    val intent = Intent(context, HelloNoteService::class.java)
                    if (enabled) context.startForegroundService(intent)
                    else context.stopService(intent)
                },
                onSelectTemplate = { id -> scope.launch { prefs.setActiveTemplateId(id) } },
                onDeleteTemplate = { id -> scope.launch { db.templateDao().deleteCustomById(id) } },
                onDeleteSummary = { id -> scope.launch { db.summaryDao().deleteById(id) } },
                onApplyOverlayPrefs = { alpha, size, pos, dark ->
                    scope.launch {
                        prefs.setOverlayAlpha(alpha)
                        prefs.setOverlayTextSize(size)
                        prefs.setOverlayPosition(pos)
                        prefs.setOverlayThemeDark(dark)
                    }
                },
                onShowPremium = { navController.navigate(Screen.Premium.route) },
                onShowOverlayCustomization = { navController.navigate(Screen.OverlayCustomization.route) }
            )
        }

        composable(Screen.Premium.route) {
            PremiumScreen(
                isPremium = isPremium,
                onPurchase = { billing.launchPurchase(context as ComponentActivity) },
                onDismiss = { navController.popBackStack() }
            )
        }

        composable(Screen.OverlayCustomization.route) {
            OverlayCustomizationScreen(
                alpha = overlayAlpha,
                textSize = overlayTextSize,
                position = overlayPosition,
                themeDark = overlayDark,
                onApply = { alpha, size, pos, dark ->
                    scope.launch {
                        prefs.setOverlayAlpha(alpha)
                        prefs.setOverlayTextSize(size)
                        prefs.setOverlayPosition(pos)
                        prefs.setOverlayThemeDark(dark)
                    }
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun HomeScaffold(
    navController: androidx.navigation.NavHostController,
    isPremium: Boolean,
    serviceEnabled: Boolean,
    activeTemplateId: String,
    templates: List<com.hellonote.data.TemplateEntity>,
    summaries: List<com.hellonote.data.SummaryEntity>,
    overlayAlpha: Float,
    overlayTextSize: Float,
    overlayPosition: String,
    overlayDark: Boolean,
    onToggleService: (Boolean) -> Unit,
    onSelectTemplate: (String) -> Unit,
    onDeleteTemplate: (String) -> Unit,
    onDeleteSummary: (String) -> Unit,
    onApplyOverlayPrefs: (Float, Float, String, Boolean) -> Unit,
    onShowPremium: () -> Unit,
    onShowOverlayCustomization: () -> Unit
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        modifier = Modifier.background(Background),
        containerColor = Background,
        bottomBar = {
            NavigationBar(containerColor = Surface, tonalElevation = 0.dp) {
                homeTabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(tabIcon(tab), contentDescription = tab.label, modifier = Modifier.size(22.dp)) },
                        label = { Text(tab.label, style = MaterialTheme.typography.labelSmall) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Primary,
                            selectedTextColor = Primary,
                            indicatorColor = Primary.copy(alpha = 0.15f),
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = HomeTab.Templates.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(HomeTab.History.route) {
                HistoryScreen(
                    summaries = summaries,
                    isPremium = isPremium,
                    onDelete = onDeleteSummary,
                    onShowPremium = onShowPremium
                )
            }
            composable(HomeTab.Templates.route) {
                TemplatesScreen(
                    templates = templates,
                    activeTemplateId = activeTemplateId,
                    isPremium = isPremium,
                    onSelectTemplate = onSelectTemplate,
                    onCreateCustom = { /* TODO: template edit */ },
                    onDeleteCustom = onDeleteTemplate,
                    onShowPremium = onShowPremium
                )
            }
            composable(HomeTab.Widget.route) {
                OverlayCustomizationScreen(
                    alpha = overlayAlpha,
                    textSize = overlayTextSize,
                    position = overlayPosition,
                    themeDark = overlayDark,
                    onApply = onApplyOverlayPrefs
                )
            }
            composable(HomeTab.Settings.route) {
                SettingsScreen(
                    isPremium = isPremium,
                    serviceEnabled = serviceEnabled,
                    onToggleService = onToggleService,
                    onOpenOverlayCustomization = onShowOverlayCustomization,
                    onShowPremium = onShowPremium,
                    onOpenPrivacyPolicy = { /* open browser */ }
                )
            }
        }
    }
}

private fun tabIcon(tab: HomeTab): ImageVector = when (tab) {
    HomeTab.History -> Icons.Default.List
    HomeTab.Templates -> Icons.Default.Description
    HomeTab.Widget -> Icons.Default.Layers
    HomeTab.Settings -> Icons.Default.Settings
    else -> Icons.Default.Circle
}

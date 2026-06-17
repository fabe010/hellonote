package com.hellonote.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Premium : Screen("premium")
    object OverlayCustomization : Screen("overlay_customization")
    object TemplateEdit : Screen("template_edit/{templateId}") {
        fun createRoute(templateId: String?) = "template_edit/${templateId ?: "new"}"
    }
}

sealed class HomeTab(val route: String, val label: String, val iconName: String) {
    object History : HomeTab("history", "History", "list")
    object Templates : HomeTab("templates", "Templates", "card")
    object Widget : HomeTab("widget", "Widget", "layers")
    object Settings : HomeTab("settings", "Settings", "settings")
}

val homeTabs = listOf(HomeTab.History, HomeTab.Templates, HomeTab.Widget, HomeTab.Settings)

package com.example.labnav41_s74405

interface BottomNavHost {
    // The menu item id that matches this page
    val selectedNavItem: Int
}

interface PageNavigator {
    // Ask the Activity to show the page for this menu item
    fun navigateTo(itemId: Int)
}
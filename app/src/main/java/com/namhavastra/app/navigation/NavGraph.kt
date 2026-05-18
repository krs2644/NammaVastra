package com.namhavastra.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.GridView
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.namhavastra.app.ui.screens.LoomGalleryScreen
import com.namhavastra.app.ui.screens.MaterialCostingScreen
import com.namhavastra.app.ui.screens.TrendBoardScreen
import com.namhavastra.app.ui.screens.WeaverStoryScreen

// ── Route Constants ───────────────────────────────────────────────────────────
object Routes {
    const val TREND_BOARD = "trend_board"
    const val LOOM_GALLERY = "loom_gallery"
    const val COSTING = "costing"
    const val STORY = "story"
}

// ── Bottom Nav Items ──────────────────────────────────────────────────────────
data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Routes.TREND_BOARD, "Trends", Icons.Default.AutoAwesome),
    BottomNavItem(Routes.LOOM_GALLERY, "Gallery", Icons.Default.GridView),
    BottomNavItem(Routes.COSTING, "Pricing", Icons.Default.Calculate),
    BottomNavItem(Routes.STORY, "Story", Icons.Default.CollectionsBookmark)
)

// ── NavGraph ──────────────────────────────────────────────────────────────────
@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.TREND_BOARD
    ) {
        composable(Routes.TREND_BOARD) {
            TrendBoardScreen()
        }
        composable(Routes.LOOM_GALLERY) {
            LoomGalleryScreen()
        }
        composable(Routes.COSTING) {
            MaterialCostingScreen()
        }
        composable(Routes.STORY) {
            WeaverStoryScreen()
        }
    }
}
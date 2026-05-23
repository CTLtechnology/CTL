package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    // Manage bookmarks in state
    val bookmarks = remember { mutableStateListOf<String>() }

    NavHost(
        navController = navController,
        startDestination = "splash",
        modifier = Modifier.fillMaxSize()
    ) {
        // 1. SPLASH SCREEN (Transition to home after 2 seconds)
        composable("splash") {
            SplashScreen(
                onTimeout = {
                    if (navController.currentDestination?.route == "splash") {
                        navController.navigate("home") {
                            // Pop splash screen off backstack so user can't return to it
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                }
            )
        }

        // 2. HOME SCREEN (Navigation Hub)
        composable("home") {
            HomeScreen(
                onNavigateToCategory = { categoryId ->
                    if (navController.currentDestination?.route == "home") {
                        if (categoryId == "gallery") {
                            navController.navigate("gallery")
                        } else {
                            navController.navigate("category/$categoryId")
                        }
                    }
                },
                onNavigateToArticle = { categoryId, itemId ->
                    if (navController.currentDestination?.route == "home") {
                        navController.navigate("article/$categoryId/$itemId")
                    }
                },
                bookmarks = bookmarks.toSet()
            )
        }

        // 3. CATEGORY LIST SCREEN (List of articles for Origins, Culture, Landmarks, Figures)
        composable(
            route = "category/{categoryId}",
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            CategoryListScreen(
                categoryId = categoryId,
                onNavigateBack = {
                    if (navController.currentDestination?.route?.startsWith("category") == true) {
                        navController.popBackStack()
                    }
                },
                onNavigateToArticle = { itemId ->
                    if (navController.currentDestination?.route?.startsWith("category") == true) {
                        navController.navigate("article/$categoryId/$itemId")
                    }
                }
            )
        }

        // 4. ARTICLE DETAIL SCREEN (The immersive reader interface with resizing fonts)
        composable(
            route = "article/{categoryId}/{itemId}",
            arguments = listOf(
                navArgument("categoryId") { type = NavType.StringType },
                navArgument("itemId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            val itemId = backStackEntry.arguments?.getString("itemId") ?: ""
            val bookmarkKey = "$categoryId:$itemId"
            val isBookmarkedByMe = bookmarks.contains(bookmarkKey)

            ArticleDetailScreen(
                categoryId = categoryId,
                itemId = itemId,
                onNavigateBack = {
                    if (navController.currentDestination?.route?.startsWith("article") == true) {
                        navController.popBackStack()
                    }
                },
                isBookmarked = isBookmarkedByMe,
                onToggleBookmark = {
                    if (isBookmarkedByMe) {
                        bookmarks.remove(bookmarkKey)
                    } else {
                        bookmarks.add(bookmarkKey)
                    }
                }
            )
        }

        // 5. GALLERY SCREEN (Photo gallery & fullscreen lightboxes)
        composable("gallery") {
            GalleryScreen(
                onNavigateBack = {
                    if (navController.currentDestination?.route == "gallery") {
                        navController.popBackStack()
                    }
                }
            )
        }
    }
}

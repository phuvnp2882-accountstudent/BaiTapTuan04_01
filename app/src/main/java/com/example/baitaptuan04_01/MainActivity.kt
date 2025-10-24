package com.example.baitaptuan04_01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.*
import com.example.baitaptuan04_01.ui.theme.LibraryViewModel
import com.example.baitaptuan04_01.ui.theme.navigation.Screen
import com.example.baitaptuan04_01.ui.theme.navigation.bottomScreens
import com.example.baitaptuan04_01.ui.theme.screens.*
import androidx.compose.runtime.Composable


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LibraryApp() }
    }
}

@Composable
fun LibraryApp(vm: LibraryViewModel = viewModel()) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomScreens.forEach { screen ->
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text(screen.label) },
                        icon = {}
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Manage.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Manage.route) { ManageScreen(navController, vm) }
            composable(Screen.Books.route) { BookListScreen(navController, vm) }
            composable(Screen.Students.route) { StudentScreen(navController, vm) }
        }
    }
}

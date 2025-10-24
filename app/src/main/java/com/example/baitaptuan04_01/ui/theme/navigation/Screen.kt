package com.example.baitaptuan04_01.ui.theme.navigation

sealed class Screen(val route: String, val label: String) {
    data object Manage : Screen("manage", "Quản lý")
    data object Books : Screen("books", "DS Sách")
    data object Students : Screen("students", "Sinh viên")
}

val bottomScreens = listOf(Screen.Manage, Screen.Books, Screen.Students)

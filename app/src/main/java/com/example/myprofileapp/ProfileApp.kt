package com.example.myprofileapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.example.myprofileapp.ui.theme.MyProfileAppTheme

@Composable
fun ProfileApp() {
    val darkTheme = remember { mutableStateOf(false) }
    val selectedScreen = remember { mutableStateOf(screens[0]) } // Default ke About

    MyProfileAppTheme(darkTheme = darkTheme.value) {
        MainScreen(
            currentScreen = selectedScreen.value,
            onScreenChange = { screen -> selectedScreen.value = screen },
            onThemeToggle = { darkTheme.value = !darkTheme.value }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileAppPreview() {
    ProfileApp()
}
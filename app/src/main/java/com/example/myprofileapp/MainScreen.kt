package com.example.myprofileapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    currentScreen: Screen,
    onScreenChange: (Screen) -> Unit,
    onThemeToggle: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Welcome Kelompok 2") }
            )
        },
        bottomBar = {
            NavigationBar {
                screens.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(imageVector = screen.icon, contentDescription = screen.title) },
                        label = { Text(text = screen.title) },
                        selected = currentScreen == screen,
                        onClick = { onScreenChange(screen) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (currentScreen.title == "About") {
                FloatingActionButton(onClick = onThemeToggle) {
                    Icon(imageVector = Icons.Default.List, contentDescription = "Toggle Theme")
                }
            }
        }
    ) { innerPadding ->
        when (currentScreen.title) {
            "About" -> AboutScreen(modifier = Modifier.padding(innerPadding))
            "Skills" -> SkillsScreen(modifier = Modifier.padding(innerPadding))
            "Contact" -> ContactScreen(modifier = Modifier.padding(innerPadding))
            else -> AboutScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}

val screens = listOf(
    Screen("About", Icons.Default.Person),
    Screen("Skills", Icons.Default.List),
    Screen("Contact", Icons.Default.Email)
)

data class Screen(
    val title: String,
    val icon: ImageVector
)
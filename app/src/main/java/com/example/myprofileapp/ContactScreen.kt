package com.example.myprofileapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContactScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Informasi Kontak
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                ContactItem(
                    icon = Icons.Default.Email,
                    text = "anggrainidini1808@gmail.com"
                )
                Spacer(modifier = Modifier.height(16.dp))
                ContactItem(
                    icon = Icons.Default.Phone,
                    text = "081341669812"
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Social Media Links
        Text(
            text = "Social Media",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Instagram", style = MaterialTheme.typography.bodyMedium)
            Text("Facebook", style = MaterialTheme.typography.bodyMedium)
            Text("Twitter", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun ContactItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}
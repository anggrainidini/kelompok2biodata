package com.example.myprofileapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.myprofileapp.ui.theme.MyProfileAppTheme

@Composable
fun MainApp() {
    MyProfileAppTheme {
        ProfileApp()
    }
}

@Preview(showBackground = true)
@Composable
fun MainAppPreview() {
    MainApp()
}
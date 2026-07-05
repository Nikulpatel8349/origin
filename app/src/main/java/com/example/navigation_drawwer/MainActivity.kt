package com.example.navigation_drawwer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navigation_drawwer.Navigation.navcontroller
import com.example.navigation_drawwer.ui.theme.Navigation_DrawwerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation_DrawwerTheme {
                navcontroller()
            }
        }
    }
}

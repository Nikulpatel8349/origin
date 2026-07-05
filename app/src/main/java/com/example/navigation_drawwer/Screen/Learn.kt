package com.example.navigation_drawwer.Screen
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Learn(modifier: Modifier = Modifier){
    Box(modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center){
        Text("Learn", fontSize = 24.sp)
    }
}

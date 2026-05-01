package com.example.homescreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun SettingScreen() {
    Box(
        modifier= Modifier.fillMaxSize(),
        contentAlignment= Alignment.Center
    ){
        Text("要做什麼？",fontSize=50.sp)
    }
}



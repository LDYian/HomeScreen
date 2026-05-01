package com.example.homescreen.components

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp) // 高度加厚
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(Color(0xFF01814A))
            .padding(top = 32.dp, start = 20.dp, end = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("訊息", fontSize = 24.sp)
        Text("標題要什麼？", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
        Text("刷新", fontSize = 24.sp)
    }
}

@Composable
fun BottomBar(currentScreen: String, onTabSelected: (String) -> Unit) { // 👈 增加這兩個參數
    Surface(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp).fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        tonalElevation = 12.dp,
        color = Color.White
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            modifier = Modifier.height(80.dp),
            windowInsets = WindowInsets(0)
        ) {
            // 這裡定義 ID，要跟 MainApp 的 when 對應
            val screenIds = listOf("home", "record", "scales", "setting")
            val labels = listOf("首頁", "紀錄", "量表", "設定")

            screenIds.forEachIndexed { index, id ->
                NavigationBarItem(
                    selected = currentScreen == id, // 👈 根據目前頁面判斷誰該變色
                    onClick = { onTabSelected(id) }, // 👈 點擊時把 id 傳出去
                    alwaysShowLabel = true,
                    label = {
                        Text(
                            labels[index],
                            fontSize = 12.sp,
                            fontWeight = if(currentScreen == id) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    icon = {
                        Text(
                            when(index){ 0->"🏠"; 1->"📋"; 2->"📊"; else->"⚙️" },
                            fontSize = 22.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFE31D2B),
                        selectedTextColor = Color(0xFFE31D2B),
                        indicatorColor = Color(0xFFFFEBEE)
                    )
                )
            }
        }
    }
}
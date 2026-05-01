package com.example.homescreen.components

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardCard(
    title: String,
    value: Int,
    goal: Int,
    unit: String,
    icon: String,
    isOverLimit: Boolean,
    modifier: Modifier = Modifier,
    positiveMode: Boolean // true: 越多越好(綠), false: 越多越糟(紅)
) {
    val progress = (value.toFloat() / goal.toFloat()).coerceIn(0f, 1f)
    // 判定顏色
    val statusColor = if (positiveMode) {
        if (isOverLimit) Color(0xFF4CAF50) else Color(0xFFFF9800)
    } else {
        if (isOverLimit) Color(0xFFE31D2B) else Color(0xFF4CAF50)
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, fontSize = 18.sp,fontWeight=FontWeight.Bold )
            Spacer(modifier = Modifier.height(12.dp))

            // 圓形儀表板視覺
            Box(contentAlignment = Alignment.Center) {
                // 背景灰圓圈
                CircularProgressIndicator(
                    progress = { 1f },
                    modifier = Modifier.size(80.dp),
                    color = Color(0xFFEEEEEE),
                    strokeWidth = 8.dp,
                    strokeCap = StrokeCap.Round,
                )
                // 進度圓圈
                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.size(80.dp),
                    color = statusColor,
                    strokeWidth = 8.dp,
                    strokeCap = StrokeCap.Round,
                )
                Text(icon, fontSize = 24.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 數值顯示
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = value.toString(),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = statusColor
                )
                Text("/$goal $unit", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 4.dp))
            }

            if (!positiveMode && isOverLimit) {
                Text("⚠️ 已超標", color = Color(0xFFE31D2B), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
@Composable
fun HorizontalDashboardBar(
    currentValue: Int,
    goalValue: Int,
    unit: String,
    barColor: Color,
    modifier: Modifier = Modifier
) {
    val progress = (currentValue.toFloat() / goalValue.toFloat()).coerceIn(0f, 1f)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        // 進度條
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp),
            color = barColor,
            trackColor = Color.Transparent,
            strokeCap = StrokeCap.Round
        )

        Text(
            text = "$currentValue / $goalValue $unit",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
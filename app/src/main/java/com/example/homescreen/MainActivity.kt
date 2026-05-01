package com.example.homescreen

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homescreen.components.BottomBar
import com.example.homescreen.components.DashboardCard
import com.example.homescreen.components.HorizontalDashboardBar
import com.example.homescreen.components.TopBar
import com.example.homescreen.ui.theme.HomeScreenTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 初始化通知
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createNotificationChannel()
        }

        // 2. 請求權限
        val requestPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { _ -> }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }

        enableEdgeToEdge()

        setContent {
            HomeScreenTheme {
                var currentScreen by remember { mutableStateOf("home") }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { TopBar() },
                    bottomBar = {
                        // 這裡連動底部的 Bar
                        BottomBar(currentScreen = currentScreen) { selected ->
                            currentScreen = selected
                        }
                    },
                    containerColor = Color(0xFFF5F5F5)
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        // 根據點擊切換中間的房間 (Screen)
                        when (currentScreen) {
                            "home" -> HomeScreen()
                            "record" -> RecordScreen()
                            "scales" -> ScaleScreen()
                            "setting" -> SettingScreen()
                        }
                    }
                }
            }
        }
    }

    // --- 通知相關功能 (這兩段我都幫你留著) ---
    @RequiresApi(Build.VERSION_CODES.O)
    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            "MONITOR_ID", "守護者監控通知", NotificationManager.IMPORTANCE_HIGH
        )
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)
    }

    fun sendMonitorNotification() {
        val builder = NotificationCompat.Builder(this, "MONITOR_ID")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("提示")
            .setContentText("這只是一個測試訊息")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            NotificationManagerCompat.from(this).notify(1001, builder.build())
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize()
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(bottom = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        EmotionStateCard()

        CountStepsCard()
        UseScreenTimeCard()
        LightCard()
        ExerciseCard()
        EattingCard()

        Spacer(modifier = Modifier.height(20.dp))

        // 顯示通知測試按鈕
        Button(
            onClick = { (context as? MainActivity)?.sendMonitorNotification() },
            modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF86A38E))
        ) {
            Text("測試發送監控通知", color = Color.White)
        }
    }
}


@Composable
fun EmotionStateCard(){
    Surface(
        modifier=Modifier.padding(16.dp).fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFFDFCF0),
        shadowElevation = 4.dp
    ){
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically){
            Text("情緒狀況", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
    }
}
@Composable
fun CountStepsCard(){
    DashboardCard(
        title = "每日步數",
        value = 1000,
        goal = 8000,
        unit = "步",
        icon = "👟",
        isOverLimit = 6500 >= 8000,
        positiveMode = false,
        modifier = Modifier.padding(16.dp).fillMaxWidth()
    )
}

@Composable
fun UseScreenTimeCard(){
    Surface(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "螢幕使用時間",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,

            )
            HorizontalDashboardBar(
                currentValue = 145,
                goalValue = 120,
                unit = "分",
                barColor = Color(0xFFE31D2B),
                modifier = Modifier.weight(1f) // 👈 使用 weight 佔滿剩餘空間
            )
        }
    }
}

@Composable
fun LightCard(){
    /*測試*/
    val context = LocalContext.current

    // 模擬現在的亮度 (Demo 時可以手動改這個數字測試)
    val currentValue = 95
    val goalValue = 100

    // 關鍵：這就是「保險絲」，紀錄是否已經發過通知
    // 使用 rememberSaveable 確保旋轉螢幕時狀態不會重置
    var hasNotified by rememberSaveable { mutableStateOf(false) }

    // 監控數值變化
    LaunchedEffect(currentValue) {
        if (currentValue >= goalValue && !hasNotified) {
            // 呼叫 MainActivity 裡的通知 function
            (context as? MainActivity)?.sendMonitorNotification()

            // 發完後立刻鎖上保險絲
            hasNotified = true
        } else if (currentValue < goalValue) {
            // 如果亮度降下來了，重置保險絲，下次達標可以再發一次
            hasNotified = false
        }
    }
    /*測試*/
    Surface(
        modifier=Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .height(150.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                "環境亮度",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
            )
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDashboardBar(
                currentValue = 100,
                goalValue = 100,
                unit ="",
                barColor=Color(0xFFFF9800)
            )
        }
    }
}
@Composable
fun ExerciseCard(){
    Surface(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("運動記錄", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Button(
                onClick = { /* 處理點擊 */ }, // 注意：Button 必須要有 onClick 參數
                modifier = Modifier.padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEBC351)
                )
            ) {
                Text("+", color = Color.White, fontSize = 20.sp)
            }
        }
    }
}

@Composable
fun EattingCard(){
    Surface(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("吃飯紀錄", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Button(
                onClick = { /* 處理點擊 */ }, // 注意：Button 必須要有 onClick 參數
                modifier = Modifier.padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEBC351)
                )
            ) {
                Text("+", color = Color.White, fontSize = 20.sp)
            }
        }
    }
}



@Composable
fun GoToOtherScreen() {
    var currentScreen by remember { mutableStateOf("home") }

    Scaffold(
        topBar = { TopBar() },
        bottomBar = {
            // 👈 這裡要把 currentScreen 傳進去，並且在點擊時更新它
            BottomBar(
                currentScreen = currentScreen,
                onTabSelected = { selectedId ->
                    currentScreen = selectedId
                }
            )
        },
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "home" -> HomeScreen()
                "record" -> RecordScreen()
                "scales" -> ScaleScreen()
                "setting" -> SettingScreen()
            }
        }
    }
}
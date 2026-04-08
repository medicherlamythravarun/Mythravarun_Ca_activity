package com.example.mythravarun

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mythravarun.ui.theme.MythravarunTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            splash()
        }
    }
}

@Composable
fun splash(){
    var showsplash by remember { mutableStateOf(true) }
    if(showsplash){
        SplashScreenComposable {
            showsplash = false
        }
    }else{
        HomeScreen()
    }
}
@Composable
fun SplashScreenComposable(onTimeout: ()-> Unit){
    LaunchedEffect(Unit) {
        delay(1000)
        onTimeout()
    }
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFADD8E6)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Image(painter = painterResource(id = R.drawable.w2), contentDescription = null)
        Text("Welcome to the Weather App")
    }
}
@Composable
fun HomeScreen() {
    val items = listOf(
        "Hyderabad - 25", "Mumbai - 30", "Punjab - 45",
        "Jalandhar - 50", "Phagwara - 30", "Haryana - 20",
        "Delhi - 25", "Himachal - 15"
    )
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(25) { index ->
            Text(text = items[index % items.size],
                fontSize = 25.sp,
                modifier = Modifier.padding(vertical = 8.dp))
        }
    }
}
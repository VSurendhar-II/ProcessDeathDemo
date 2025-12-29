package com.example.processdeathdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.processdeathdemo.ui.theme.ProcessDeathDemoTheme
import com.google.gson.Gson

data class MediaInfo(val uri: String, val timePassed: Long, val fileName: String)

val emptyMediaInfo = MediaInfo("", 0, "")
val emptyMediaInfoStr = Gson().toJson(emptyMediaInfo)

class MainActivity2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel by viewModels<MainViewModel>()
            LaunchedEffect(Unit) {
                viewModel.handleIntent(intent)
            }
            ProcessDeathDemoTheme {
                val mediaInfo by viewModel.mediaInfo.collectAsStateWithLifecycle()
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Green)
                ) { innerPadding ->
                    Greeting2(
                        name = "MainActivity2", modifier = Modifier.padding(innerPadding)
                    )
                    Log.i("Surendhar TAG", "onCreate: $mediaInfo")
                }
            }
        }
    }
}

@Composable
fun Greeting2(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Green),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name, modifier = modifier, fontSize = 30.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    ProcessDeathDemoTheme {
        Greeting2("Android")
    }
}
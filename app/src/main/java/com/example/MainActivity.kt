package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.FotoSyncApp
import com.example.ui.theme.FotoSyncTheme
import com.example.ui.viewmodel.FotoSyncViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            FotoSyncTheme(darkTheme = true, dynamicColor = false) {
                val viewModel: FotoSyncViewModel = viewModel()
                FotoSyncApp(viewModel = viewModel)
            }
        }
    }
}

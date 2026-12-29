package com.example.productfireapp

import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.productfireapp.account_screen.AccountScreen
import com.example.productfireapp.navigation.NavigationGraph
import com.example.productfireapp.presentation.screens.order_succes.OrderSuccessScreen
import com.example.productfireapp.track_order.TrackOrderScreen
import com.example.productfireapp.ui.theme.ProductFireAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        enableEdgeToEdge()
        setContent {
            ProductFireAppTheme {
               NavigationGraph()
            }
        }
    }
}

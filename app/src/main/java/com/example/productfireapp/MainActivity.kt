package com.example.productfireapp

import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import com.example.productfireapp.add_credit_card.AddCreditCardScreen
import com.example.productfireapp.add_credit_card.AddCreditCardScreen2
import com.example.productfireapp.add_credit_card.CreditCardImage
import com.example.productfireapp.navigation.NavigationGraph
import com.example.productfireapp.payment_method.PaymentScreen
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

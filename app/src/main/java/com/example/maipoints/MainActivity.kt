package com.example.maipoints

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.maipoints.ui.theme.MaiPointsTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            MaiPointsTheme {
                NavHost(
                    navHostController = navController,
                    startDestination = Screens.LoginScreen.route,
                    onLogin = { email, password ->
                        lifecycleScope.launch {
                            MyApi.login(email, password)
                        }
                    }
                )
            }
        }
    }
}


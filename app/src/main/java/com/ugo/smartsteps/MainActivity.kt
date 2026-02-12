package com.ugo.smartsteps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.ugo.core.presentation.designsystem.BackgroundTertiary
import com.ugo.core.presentation.designsystem.SmartStepsTheme
import com.ugo.core.presentation.designsystem.components.HomePermissionDisplay
import com.ugo.core.presentation.designsystem.extended
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var keepSplashScreen = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                keepSplashScreen
            }
        }

        lifecycleScope.launch {
            delay(3000L)
            keepSplashScreen = false
        }
        setContent {
            SmartStepsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.extended.backgroundSecondary
                ) {
                    NavigationRoot(
                        navController = rememberNavController(),
                    )
                }

            }
        }
    }
}
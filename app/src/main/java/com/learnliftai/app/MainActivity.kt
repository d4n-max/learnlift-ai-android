package com.learnliftai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import com.learnliftai.app.ui.navigation.LearnLiftApp
import com.learnliftai.app.ui.theme.LearnLiftAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Apps targeting API 35+ are drawn edge-to-edge and API 36 removes the opt-out.
        // This makes the status/navigation bar icons follow the system light/dark theme;
        // without it the theme's windowLightStatusBar=false leaves white icons on the
        // light app background. Insets are already handled by the Scaffold innerPadding.
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            LearnLiftAITheme {
                LearnLiftApp()
            }
        }
    }
}

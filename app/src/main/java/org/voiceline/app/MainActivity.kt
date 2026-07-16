package org.voiceline.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import org.voiceline.app.ui.VoiceLineApp
import org.voiceline.app.ui.theme.VoiceLineTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            VoiceLineTheme { VoiceLineApp() }
        }
    }
}

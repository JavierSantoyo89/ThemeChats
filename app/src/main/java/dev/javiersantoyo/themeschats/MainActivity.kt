package dev.javiersantoyo.themeschats

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import dev.javiersantoyo.themeschats.enums.Themes
import dev.javiersantoyo.themeschats.ui.apptheme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            var themeSelected by remember { mutableStateOf(Themes.SUNSET) }

            AppTheme(theme = themeSelected, isDinamicColors = false) {
                ChatScreen( changeTheme = { })
            }
        }
    }
}

package dev.javiersantoyo.themeschats.ui.apptheme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import dev.javiersantoyo.themeschats.enums.Themes
import dev.javiersantoyo.themeschats.ui.apptheme.themes.natural.LightNaturalMode
import dev.javiersantoyo.themeschats.ui.apptheme.themes.natural.darkNaturalMode
import dev.javiersantoyo.themeschats.ui.apptheme.themes.original.LightOriginalMode
import dev.javiersantoyo.themeschats.ui.apptheme.themes.original.darkOriginalMode
import dev.javiersantoyo.themeschats.ui.apptheme.themes.sunset.LightSunsetMode
import dev.javiersantoyo.themeschats.ui.apptheme.themes.sunset.darkSunsetMode


@Composable

fun AppTheme(
    // Select theme
    theme: Themes,
    isDinamicColors: Boolean = false, // version 12+/ API 31+
    isDarkMode: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    // TODO: set colorScheme
    var colors: ColorScheme
    if(isDinamicColors ){
        val contextLocal = LocalContext.current
        colors = if(isDarkMode) dynamicDarkColorScheme(contextLocal) else dynamicLightColorScheme(contextLocal)
    } else{
        colors = when(theme){
            Themes.ORIGINAL -> if (isDarkMode) darkOriginalMode else LightOriginalMode
            Themes.NATURAL -> if (isDarkMode) darkNaturalMode else LightNaturalMode
            Themes.SUNSET -> if (isDarkMode) darkSunsetMode else LightSunsetMode
        }
//         colors = if (isDarkMode) darkNaturalMode else LightNaturalMode
    }


    // Todo: set typography
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
package com.example.yapracticumsprint27cohort23.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

private val LightCustomColors = CustomColors(
    buttonColors = ButtonColors(
        defaultColors = ButtonStateColors(
            backgroundColor = DefaultButtonBackgroundColorLight,
            textColor = DefaultButtonTextColorLight
        ),
        warningColors = ButtonStateColors(
            backgroundColor = WarningButtonBackgroundColorLight,
            textColor = WarningButtonTextColorLight
        )
    )
)

private val DarkCustomColors = CustomColors(
    buttonColors = ButtonColors(
        defaultColors = ButtonStateColors(
            backgroundColor = DefaultButtonBackgroundColorDark,
            textColor = DefaultButtonTextColorDark
        ),
        warningColors = ButtonStateColors(
            backgroundColor = WarningButtonBackgroundColorDark,
            textColor = WarningButtonTextColorDark
        )
    )
)

data class ButtonStateColors(
    val backgroundColor: Color,
    val textColor: Color
)

data class ButtonColors(
    val defaultColors: ButtonStateColors,
    val warningColors: ButtonStateColors
)

data class CustomColors(
    val buttonColors: ButtonColors
)

val LocalCustomColors = staticCompositionLocalOf<CustomColors> {
    error("Invalid colors")
}

val LocalCustomTypography = staticCompositionLocalOf<CustomTypography> {
    error("Invalid Typography")
}

@Composable
fun YaPracticumSprint27Cohort23Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val customColors = if (isSystemInDarkTheme()) DarkCustomColors else LightCustomColors

    CompositionLocalProvider(
        LocalCustomColors provides customColors,
        LocalCustomTypography provides Typography
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content
        )
    }
}
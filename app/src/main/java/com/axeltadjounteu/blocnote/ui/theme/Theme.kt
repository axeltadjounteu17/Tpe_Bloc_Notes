package com.axeltadjounteu.blocnote.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme =
        darkColorScheme(
                primary = PrimaryBlue,
                secondary = PrimaryBlue,
                tertiary = PrimaryBlue,
                background = DarkBackground,
                surface = CardBackground,
                onPrimary = TextWhite,
                onSecondary = TextWhite,
                onTertiary = TextWhite,
                onBackground = TextWhite,
                onSurface = TextWhite,
                error = DeleteRed
        )

private val LightColorScheme =
        lightColorScheme(
                primary = LightPrimaryBlue,
                secondary = LightPrimaryBlue,
                tertiary = LightPrimaryBlue,
                background = LightBackground,
                surface = LightCardBackground,
                onPrimary = TextWhite,
                onSecondary = TextWhite,
                onTertiary = TextWhite,
                onBackground = LightTextDark,
                onSurface = LightTextDark,
                error = LightDeleteRed
        )

@Composable
fun SuperNoteTheme(
        darkTheme: Boolean = isSystemInDarkTheme(),
        // Dynamic color is available on Android 12+
        dynamicColor: Boolean = false,
        content: @Composable () -> Unit
) {
        val context = LocalContext.current
        val preferencesManager = remember {
                com.axeltadjounteu.blocnote.data.PreferencesManager(context)
        }
        val themePreference by
                preferencesManager.themeFlow.collectAsState(initial = "Système par défaut")

        // Determine which theme to use based on user preference
        val useDarkTheme =
                when (themePreference) {
                        "Clair" -> false
                        "Sombre" -> true
                        else -> darkTheme // "Système par défaut"
                }

        val colorScheme =
                when {
                        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                                if (useDarkTheme) dynamicDarkColorScheme(context)
                                else dynamicLightColorScheme(context)
                        }
                        useDarkTheme -> DarkColorScheme
                        else -> LightColorScheme
                }

        val view = LocalView.current
        if (!view.isInEditMode) {
                SideEffect {
                        val window = (view.context as Activity).window
                        @Suppress("DEPRECATION")
                        window.statusBarColor = colorScheme.background.toArgb()
                        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
                                !useDarkTheme
                }
        }

        val textSizePreference by
                preferencesManager.textSizeFlow.collectAsState(initial = "Normale")

        val fontScale =
                when (textSizePreference) {
                        "Petite" -> 0.85f
                        "Normale" -> 1.0f
                        "Grande" -> 1.15f
                        "Très grande" -> 1.3f
                        else -> 1.0f
                }

        val typography =
                androidx.compose.material3.Typography(
                        displayLarge =
                                Typography.displayLarge.copy(
                                        fontSize = Typography.displayLarge.fontSize * fontScale
                                ),
                        displayMedium =
                                Typography.displayMedium.copy(
                                        fontSize = Typography.displayMedium.fontSize * fontScale
                                ),
                        displaySmall =
                                Typography.displaySmall.copy(
                                        fontSize = Typography.displaySmall.fontSize * fontScale
                                ),
                        headlineLarge =
                                Typography.headlineLarge.copy(
                                        fontSize = Typography.headlineLarge.fontSize * fontScale
                                ),
                        headlineMedium =
                                Typography.headlineMedium.copy(
                                        fontSize = Typography.headlineMedium.fontSize * fontScale
                                ),
                        headlineSmall =
                                Typography.headlineSmall.copy(
                                        fontSize = Typography.headlineSmall.fontSize * fontScale
                                ),
                        titleLarge =
                                Typography.titleLarge.copy(
                                        fontSize = Typography.titleLarge.fontSize * fontScale
                                ),
                        titleMedium =
                                Typography.titleMedium.copy(
                                        fontSize = Typography.titleMedium.fontSize * fontScale
                                ),
                        titleSmall =
                                Typography.titleSmall.copy(
                                        fontSize = Typography.titleSmall.fontSize * fontScale
                                ),
                        bodyLarge =
                                Typography.bodyLarge.copy(
                                        fontSize = Typography.bodyLarge.fontSize * fontScale
                                ),
                        bodyMedium =
                                Typography.bodyMedium.copy(
                                        fontSize = Typography.bodyMedium.fontSize * fontScale
                                ),
                        bodySmall =
                                Typography.bodySmall.copy(
                                        fontSize = Typography.bodySmall.fontSize * fontScale
                                ),
                        labelLarge =
                                Typography.labelLarge.copy(
                                        fontSize = Typography.labelLarge.fontSize * fontScale
                                ),
                        labelMedium =
                                Typography.labelMedium.copy(
                                        fontSize = Typography.labelMedium.fontSize * fontScale
                                ),
                        labelSmall =
                                Typography.labelSmall.copy(
                                        fontSize = Typography.labelSmall.fontSize * fontScale
                                )
                )

        MaterialTheme(colorScheme = colorScheme, typography = typography, content = content)
}

package com.mindmatrix.togalugombe.util

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/**
 * Wraps the activity's base context with a configuration that uses the chosen
 * Locale ("en" or "kn"). All resource lookups (`stringResource`,
 * `getString`, etc.) inside the wrapped context resolve via that locale, so
 * switching languages flips strings.xml -> values-kn/strings.xml app-wide.
 */
object LocaleManager {

    fun applyLocale(context: Context, languageCode: String): Context {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(locale)
        configuration.setLayoutDirection(locale)
        return context.createConfigurationContext(configuration)
    }
}

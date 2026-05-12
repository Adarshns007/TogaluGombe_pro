package com.mindmatrix.togalugombe.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.core.os.LocaleListCompat

/**
 * Applies a per-app locale at runtime.
 *
 * On Android 13+ this delegates to AppCompatDelegate's per-app language API.
 * On earlier APIs the same call still works — AppCompat handles back-compat.
 */
object LocaleHelper {

    @Composable
    fun ApplyLocale(language: AppLanguage) {
        LaunchedEffect(language) {
            val tag = when (language) {
                AppLanguage.ENGLISH -> "en"
                AppLanguage.KANNADA -> "kn"
            }
            androidx.appcompat.app.AppCompatDelegate
                .setApplicationLocales(LocaleListCompat.forLanguageTags(tag))
        }
    }
}

enum class AppLanguage(val tag: String) {
    ENGLISH("en"),
    KANNADA("kn");

    companion object {
        fun fromTag(tag: String?): AppLanguage =
            entries.firstOrNull { it.tag == tag } ?: ENGLISH
    }
}

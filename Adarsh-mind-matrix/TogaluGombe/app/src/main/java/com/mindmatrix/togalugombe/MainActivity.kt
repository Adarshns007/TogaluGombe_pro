package com.mindmatrix.togalugombe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindmatrix.togalugombe.presentation.navigation.AppNavGraph
import com.mindmatrix.togalugombe.presentation.screens.settings.SettingsViewModel
import com.mindmatrix.togalugombe.presentation.theme.TogaluGombeTheme
import com.mindmatrix.togalugombe.util.LocaleHelper
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single-Activity host. All screens are Composables routed by [AppNavGraph].
 *
 * The activity reads the persisted language preference and applies it via
 * [LocaleHelper] BEFORE inflating any Composable, so the very first frame is
 * already in the right language.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            // We always force dark mode — PDF: "Dark theme to mimic the shadow-theater aesthetic"
            TogaluGombeTheme(darkTheme = true) {
                val settingsVm: SettingsViewModel = hiltViewModel()
                val lang by settingsVm.language.collectAsState()
                LocaleHelper.ApplyLocale(lang)

                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavGraph()
                }
            }
        }
    }
}

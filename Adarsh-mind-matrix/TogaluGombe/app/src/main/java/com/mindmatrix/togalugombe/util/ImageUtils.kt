package com.mindmatrix.togalugombe.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.mindmatrix.togalugombe.R

object ImageUtils {
    @Composable
    fun rememberImageModel(url: String): Any {
        val context = LocalContext.current
        return remember(url) {
            if (url.startsWith("res:")) {
                val resName = url.removePrefix("res:")
                val resId = context.resources.getIdentifier(resName, "drawable", context.packageName)
                if (resId != 0) resId else R.drawable.puppet_placeholder
            } else {
                url
            }
        }
    }
}

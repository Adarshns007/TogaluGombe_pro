package com.mindmatrix.togalugombe.util

/**
 * Generic UI-state holder used by view-models. Lets a screen render Loading,
 * Success or Error from a single sealed type without juggling nullable fields.
 */
sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

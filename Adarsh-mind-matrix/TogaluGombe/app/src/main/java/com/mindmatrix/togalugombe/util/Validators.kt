package com.mindmatrix.togalugombe.util

import com.mindmatrix.togalugombe.R

/** Thrown by use-cases to signal user-facing validation failures. */
class ValidationException(
    val messageRes: Int,
    message: String? = null
) : RuntimeException(message ?: "Validation failed")

/** Pure functions — easy to unit-test, no Android dependencies. */
object Validators {

    fun requireName(name: String) {
        if (name.isBlank() || name.trim().length < 2)
            throw ValidationException(R.string.error_name_required)
    }

    /** Indian 10-digit phone — adjust regex if you target other regions. */
    fun requirePhone(phone: String) {
        val cleaned = phone.trim()
        if (!cleaned.matches(Regex("^[6-9]\\d{9}$")))
            throw ValidationException(R.string.error_phone_required)
    }

    fun requireQuantity(qty: Int) {
        if (qty < 1) throw ValidationException(messageRes = -1, message = "Quantity must be ≥ 1")
    }
}

/** Generic Result wrapper used by ViewModels to surface success/error state. */
sealed interface UiResult<out T> {
    data object Loading : UiResult<Nothing>
    data class Success<T>(val data: T) : UiResult<T>
    data class Error(val messageRes: Int, val fallback: String = "") : UiResult<Nothing>
}

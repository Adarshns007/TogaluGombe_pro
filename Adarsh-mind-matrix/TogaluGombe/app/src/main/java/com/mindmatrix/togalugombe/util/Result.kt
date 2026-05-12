package com.mindmatrix.togalugombe.util

/**
 * Generic monad-like wrapper for repository/use-case results.
 * Keeps domain layer free of framework types and gives ViewModels
 * a uniform success/error/loading channel.
 */
sealed class Result<out T> {
    data object Loading : Result<Nothing>()
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String, val cause: Throwable? = null) : Result<Nothing>()
}

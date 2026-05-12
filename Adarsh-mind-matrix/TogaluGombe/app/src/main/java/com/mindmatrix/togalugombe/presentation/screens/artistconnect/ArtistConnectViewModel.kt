package com.mindmatrix.togalugombe.presentation.screens.artistconnect

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.togalugombe.R
import com.mindmatrix.togalugombe.domain.model.Booking
import com.mindmatrix.togalugombe.domain.model.Product
import com.mindmatrix.togalugombe.domain.model.ProductType
import com.mindmatrix.togalugombe.domain.usecase.CreateBookingUseCase
import com.mindmatrix.togalugombe.domain.usecase.GetBookingsUseCase
import com.mindmatrix.togalugombe.domain.usecase.GetProductsUseCase
import com.mindmatrix.togalugombe.util.ValidationException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * State holder for Artist Connect (Workshops / Shop / My Bookings tabs).
 */
@HiltViewModel
class ArtistConnectViewModel @Inject constructor(
    getProducts: GetProductsUseCase,
    getBookings: GetBookingsUseCase,
    private val createBooking: CreateBookingUseCase
) : ViewModel() {

    private val _allProducts = getProducts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val workshops: StateFlow<List<Product>> = _allProducts
        .map { list -> list.filter { it.type == ProductType.WORKSHOP } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val miniatures: StateFlow<List<Product>> = _allProducts
        .map { list -> list.filter { it.type == ProductType.MINIATURE } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val bookings: StateFlow<List<Booking>> = getBookings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    /** Holds the product the user is currently booking; null = sheet closed. */
    private val _activeProduct = MutableStateFlow<Product?>(null)
    val activeProduct: StateFlow<Product?> = _activeProduct.asStateFlow()

    /** Either a successful confirmation or a validation error, surfaced once. */
    private val _toast = MutableStateFlow<ToastEvent?>(null)
    val toast: StateFlow<ToastEvent?> = _toast.asStateFlow()

    fun openBookingFor(product: Product) { _activeProduct.value = product }
    fun closeBookingSheet()                { _activeProduct.value = null }
    fun consumeToast()                     { _toast.value = null }

    fun submitBooking(name: String, phone: String, qty: Int) {
        val product = _activeProduct.value ?: return
        viewModelScope.launch {
            try {
                createBooking(product.id, name, phone, qty)
                _toast.value = ToastEvent.Success(R.string.booking_success)
                _activeProduct.value = null
            } catch (e: ValidationException) {
                _toast.value = ToastEvent.Error(e.messageRes)
            } catch (t: Throwable) {
                _toast.value = ToastEvent.Error(-1, t.message ?: "Unknown error")
            }
        }
    }
}

sealed interface ToastEvent {
    data class Success(val messageRes: Int) : ToastEvent
    data class Error(val messageRes: Int, val fallback: String = "") : ToastEvent
}

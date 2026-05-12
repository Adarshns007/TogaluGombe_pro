package com.mindmatrix.togalugombe.domain.usecase

import com.mindmatrix.togalugombe.domain.model.Booking
import com.mindmatrix.togalugombe.domain.repository.BookingRepository
import com.mindmatrix.togalugombe.domain.repository.HistoryFeedRepository
import com.mindmatrix.togalugombe.domain.repository.PlayRepository
import com.mindmatrix.togalugombe.domain.repository.ProductRepository
import com.mindmatrix.togalugombe.domain.repository.PuppetRepository
import com.mindmatrix.togalugombe.domain.repository.SceneRepository
import com.mindmatrix.togalugombe.util.ValidationException
import com.mindmatrix.togalugombe.util.Validators
import javax.inject.Inject

/**
 * Use-cases (Single-Responsibility): each class wraps exactly one piece of
 * business logic. ViewModels invoke these instead of touching repositories
 * directly, which keeps validation/orchestration testable in isolation.
 */

class GetPlaysUseCase @Inject constructor(private val repo: PlayRepository) {
    operator fun invoke() = repo.observePlays()
}

class GetPlayByIdUseCase @Inject constructor(private val repo: PlayRepository) {
    suspend operator fun invoke(id: Long) = repo.getPlay(id)
}

class GetScenesForPlayUseCase @Inject constructor(private val repo: SceneRepository) {
    operator fun invoke(playId: Long) = repo.observeScenes(playId)
}

class GetSceneByIdUseCase @Inject constructor(private val repo: SceneRepository) {
    operator fun invoke(id: Long) = repo.getScene(id)
}

class GetPuppetsUseCase @Inject constructor(private val repo: PuppetRepository) {
    operator fun invoke() = repo.observePuppets()
}

class GetPuppetByIdUseCase @Inject constructor(private val repo: PuppetRepository) {
    suspend operator fun invoke(id: Long) = repo.getPuppet(id)
}

class GetProductsUseCase @Inject constructor(private val repo: ProductRepository) {
    operator fun invoke() = repo.observeProducts()
}

class GetBookingsUseCase @Inject constructor(private val repo: BookingRepository) {
    operator fun invoke() = repo.observeBookings()
}

/**
 * Centralises validation for a new booking. Throws [ValidationException] with
 * a string-resource id so the ViewModel can surface a localized error.
 */
class CreateBookingUseCase @Inject constructor(
    private val productRepo: ProductRepository,
    private val bookingRepo: BookingRepository,
) {
    suspend operator fun invoke(
        productId: Long,
        customerName: String,
        phone: String,
        quantity: Int
    ): Long {
        Validators.requireName(customerName)
        Validators.requirePhone(phone)
        Validators.requireQuantity(quantity)

        val product = productRepo.getProduct(productId)
            ?: throw ValidationException(messageRes = -1, message = "Product not found")

        val booking = Booking(
            id = 0,
            productId = product.id,
            productTitle = product.titleEn,
            customerName = customerName.trim(),
            phone = phone.trim(),
            quantity = quantity,
            totalInr = product.priceInr * quantity,
            createdAt = System.currentTimeMillis()
        )
        return bookingRepo.createBooking(booking)
    }
}

class GetHistoryFeedUseCase @Inject constructor(private val repo: HistoryFeedRepository) {
    operator fun invoke() = repo.observeFeed()
}

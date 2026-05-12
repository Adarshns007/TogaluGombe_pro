package com.mindmatrix.togalugombe.domain.repository

import com.mindmatrix.togalugombe.domain.model.Booking
import com.mindmatrix.togalugombe.domain.model.HistoryFeedItem
import com.mindmatrix.togalugombe.domain.model.Play
import com.mindmatrix.togalugombe.domain.model.Product
import com.mindmatrix.togalugombe.domain.model.Puppet
import com.mindmatrix.togalugombe.domain.model.Scene
import kotlinx.coroutines.flow.Flow

/**
 * Repository interfaces. The UI layer depends only on these abstractions —
 * concrete implementations live in :data and are injected by Hilt
 * (Dependency Inversion).
 */

interface PlayRepository {
    fun observePlays(): Flow<List<Play>>
    suspend fun getPlay(id: Long): Play?
}

interface SceneRepository {
    fun observeScenes(playId: Long): Flow<List<Scene>>
    fun getScene(id: Long): Flow<Scene?>
}

interface PuppetRepository {
    fun observePuppets(): Flow<List<Puppet>>
    suspend fun getPuppet(id: Long): Puppet?
}

interface ProductRepository {
    fun observeProducts(): Flow<List<Product>>
    suspend fun getProduct(id: Long): Product?
}

interface BookingRepository {
    fun observeBookings(): Flow<List<Booking>>
    suspend fun createBooking(booking: Booking): Long
}

interface HistoryFeedRepository {
    fun observeFeed(): Flow<List<HistoryFeedItem>>
}

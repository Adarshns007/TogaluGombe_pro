package com.mindmatrix.togalugombe.data.repository

import com.mindmatrix.togalugombe.data.local.dao.BookingDao
import com.mindmatrix.togalugombe.data.local.dao.HistoryFeedDao
import com.mindmatrix.togalugombe.data.local.dao.PlayDao
import com.mindmatrix.togalugombe.data.local.dao.ProductDao
import com.mindmatrix.togalugombe.data.local.dao.PuppetDao
import com.mindmatrix.togalugombe.data.local.dao.SceneDao
import com.mindmatrix.togalugombe.data.local.entity.BookingEntity
import com.mindmatrix.togalugombe.data.local.entity.HistoryFeedEntity
import com.mindmatrix.togalugombe.data.local.entity.PlayEntity
import com.mindmatrix.togalugombe.data.local.entity.ProductEntity
import com.mindmatrix.togalugombe.data.local.entity.PuppetEntity
import com.mindmatrix.togalugombe.data.local.entity.SceneEntity
import com.mindmatrix.togalugombe.domain.model.Booking
import com.mindmatrix.togalugombe.domain.model.HistoryFeedItem
import com.mindmatrix.togalugombe.domain.model.Play
import com.mindmatrix.togalugombe.domain.model.Product
import com.mindmatrix.togalugombe.domain.model.ProductType
import com.mindmatrix.togalugombe.domain.model.Puppet
import com.mindmatrix.togalugombe.domain.model.Scene
import com.mindmatrix.togalugombe.domain.repository.BookingRepository
import com.mindmatrix.togalugombe.domain.repository.HistoryFeedRepository
import com.mindmatrix.togalugombe.domain.repository.PlayRepository
import com.mindmatrix.togalugombe.domain.repository.ProductRepository
import com.mindmatrix.togalugombe.domain.repository.PuppetRepository
import com.mindmatrix.togalugombe.domain.repository.SceneRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository implementations.
 *
 * Each one converts Room entities -> domain models so the upper layers never
 * see persistence types. Mapping functions are private at file level so they
 * stay implementation details.
 */

private fun PlayEntity.toDomain() = Play(id, titleEn, titleKn, descriptionEn, descriptionKn, coverUrl, musicUrl)
private fun SceneEntity.toDomain() = Scene(id, playId, orderIndex, titleEn, titleKn, summaryEn, summaryKn, imageUrl, videoUrl)
private fun PuppetEntity.toDomain() = Puppet(id, nameEn, nameKn, imageUrl, powersEn, powersKn, symbolismEn, symbolismKn, descriptionEn, descriptionKn, appearsInPlayId)
private fun ProductEntity.toDomain() = Product(
    id = id,
    type = runCatching { ProductType.valueOf(type) }.getOrDefault(ProductType.MINIATURE),
    titleEn = titleEn, titleKn = titleKn,
    descriptionEn = descriptionEn, descriptionKn = descriptionKn,
    priceInr = priceInr, imageUrl = imageUrl
)
private fun BookingEntity.toDomain() = Booking(id, productId, productTitle, customerName, phone, quantity, totalInr, createdAt)
private fun HistoryFeedEntity.toDomain() =
    HistoryFeedItem(id, titleEn, titleKn, descriptionEn, descriptionKn, videoUrl, thumbnailUrl, duration, category)

@Singleton
class PlayRepositoryImpl @Inject constructor(private val dao: PlayDao) : PlayRepository {
    override fun observePlays(): Flow<List<Play>> = dao.observeAll().map { it.map(PlayEntity::toDomain) }
    override suspend fun getPlay(id: Long): Play? = dao.getById(id)?.toDomain()
}

@Singleton
class SceneRepositoryImpl @Inject constructor(private val dao: SceneDao) : SceneRepository {
    override fun observeScenes(playId: Long): Flow<List<Scene>> =
        dao.observeForPlay(playId).map { it.map(SceneEntity::toDomain) }

    override fun getScene(id: Long): Flow<Scene?> =
        dao.getById(id).map { it?.toDomain() }
}

@Singleton
class PuppetRepositoryImpl @Inject constructor(private val dao: PuppetDao) : PuppetRepository {
    override fun observePuppets(): Flow<List<Puppet>> = dao.observeAll().map { it.map(PuppetEntity::toDomain) }
    override suspend fun getPuppet(id: Long): Puppet? = dao.getById(id)?.toDomain()
}

@Singleton
class ProductRepositoryImpl @Inject constructor(private val dao: ProductDao) : ProductRepository {
    override fun observeProducts(): Flow<List<Product>> = dao.observeAll().map { it.map(ProductEntity::toDomain) }
    override suspend fun getProduct(id: Long): Product? = dao.getById(id)?.toDomain()
}

@Singleton
class BookingRepositoryImpl @Inject constructor(private val dao: BookingDao) : BookingRepository {
    override fun observeBookings(): Flow<List<Booking>> = dao.observeAll().map { it.map(BookingEntity::toDomain) }
    override suspend fun createBooking(booking: Booking): Long {
        val entity = BookingEntity(
            productId = booking.productId,
            productTitle = booking.productTitle,
            customerName = booking.customerName,
            phone = booking.phone,
            quantity = booking.quantity,
            totalInr = booking.totalInr,
            createdAt = booking.createdAt
        )
        return dao.insert(entity)
    }
}

@Singleton
class HistoryFeedRepositoryImpl @Inject constructor(private val dao: HistoryFeedDao) : HistoryFeedRepository {
    override fun observeFeed(): Flow<List<HistoryFeedItem>> =
        dao.observeAll().map { it.map(HistoryFeedEntity::toDomain) }
}

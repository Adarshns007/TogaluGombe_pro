package com.mindmatrix.togalugombe.domain.model

/**
 * Pure domain models.
 *
 * The `data` package converts Room entities into these so the UI layer is
 * never coupled to persistence details (Clean Architecture / SOLID-D).
 */

/** A play / epic story (Ramayana, Mahabharata, ...). */
data class Play(
    val id: Long,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val coverUrl: String,
    val musicUrl: String?
)

/** One scene inside a play. Live Assist swipes through these. */
data class Scene(
    val id: Long,
    val playId: Long,
    val orderIndex: Int,
    val titleEn: String,
    val titleKn: String,
    val summaryEn: String,
    val summaryKn: String,
    val imageUrl: String,
    val videoUrl: String
)

/** A character puppet shown in the gallery. */
data class Puppet(
    val id: Long,
    val nameEn: String,
    val nameKn: String,
    val imageUrl: String,
    val powersEn: String,
    val powersKn: String,
    val symbolismEn: String,
    val symbolismKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val appearsInPlayId: Long
)

/** A miniature puppet or workshop slot a user can purchase / book. */
data class Product(
    val id: Long,
    val type: ProductType,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val priceInr: Int,
    val imageUrl: String
)

enum class ProductType { WORKSHOP, MINIATURE }

/** A confirmed booking / purchase saved locally. */
data class Booking(
    val id: Long,
    val productId: Long,
    val productTitle: String,
    val customerName: String,
    val phone: String,
    val quantity: Int,
    val totalInr: Int,
    val createdAt: Long
)

/** Short video item shown in the History Feed (rendered with ExoPlayer). */
data class HistoryFeedItem(
    val id: Long,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val videoUrl: String,
    val thumbnailUrl: String,
    val duration: String,
    val category: String
)

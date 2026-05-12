package com.mindmatrix.togalugombe.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entities. Kept in one file because they are small data holders and live
 * together logically — separate files would only add navigation overhead.
 */

@Entity(tableName = "plays")
data class PlayEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val coverUrl: String,
    val musicUrl: String?
)

@Entity(
    tableName = "scenes",
    foreignKeys = [
        ForeignKey(
            entity = PlayEntity::class,
            parentColumns = ["id"],
            childColumns = ["playId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("playId")]
)
data class SceneEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val playId: Long,
    val orderIndex: Int,
    val titleEn: String,
    val titleKn: String,
    val summaryEn: String,
    val summaryKn: String,
    val imageUrl: String,
    val videoUrl: String
)

@Entity(tableName = "puppets", indices = [Index("appearsInPlayId")])
data class PuppetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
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

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String,            // "WORKSHOP" or "MINIATURE"
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val priceInr: Int,
    val imageUrl: String
)

@Entity(tableName = "bookings", indices = [Index("productId")])
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: Long,
    val productTitle: String,
    val customerName: String,
    val phone: String,
    val quantity: Int,
    val totalInr: Int,
    val createdAt: Long
)

@Entity(tableName = "history_feed")
data class HistoryFeedEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val videoUrl: String,
    val thumbnailUrl: String,
    val duration: String = "0:00",
    val category: String = "Documentary"
)

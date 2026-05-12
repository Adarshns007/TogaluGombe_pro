package com.mindmatrix.togalugombe.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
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

@Database(
    entities = [
        PlayEntity::class,
        SceneEntity::class,
        PuppetEntity::class,
        ProductEntity::class,
        BookingEntity::class,
        HistoryFeedEntity::class
    ],
    version = 12,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun playDao(): PlayDao
    abstract fun sceneDao(): SceneDao
    abstract fun puppetDao(): PuppetDao
    abstract fun productDao(): ProductDao
    abstract fun bookingDao(): BookingDao
    abstract fun historyFeedDao(): HistoryFeedDao

    companion object { const val NAME = "togalu_gombe.db" }
}

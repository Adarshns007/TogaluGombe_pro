package com.mindmatrix.togalugombe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mindmatrix.togalugombe.data.local.entity.BookingEntity
import com.mindmatrix.togalugombe.data.local.entity.HistoryFeedEntity
import com.mindmatrix.togalugombe.data.local.entity.PlayEntity
import com.mindmatrix.togalugombe.data.local.entity.ProductEntity
import com.mindmatrix.togalugombe.data.local.entity.PuppetEntity
import com.mindmatrix.togalugombe.data.local.entity.SceneEntity
import kotlinx.coroutines.flow.Flow

/**
 * All DAOs in one file — the concerns are so similar that splitting them
 * 1-per-file produces six near-identical files. Each DAO is still its own
 * focused interface (Single Responsibility).
 */

@Dao
interface PlayDao {
    @Query("SELECT * FROM plays ORDER BY id ASC")
    fun observeAll(): Flow<List<PlayEntity>>

    @Query("SELECT * FROM plays WHERE id = :id")
    suspend fun getById(id: Long): PlayEntity?

    @Query("SELECT COUNT(*) FROM plays")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<PlayEntity>): List<Long>
}

@Dao
interface SceneDao {
    @Query("SELECT * FROM scenes WHERE playId = :playId ORDER BY orderIndex ASC")
    fun observeForPlay(playId: Long): Flow<List<SceneEntity>>

    @Query("SELECT * FROM scenes WHERE id = :id")
    fun getById(id: Long): Flow<SceneEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<SceneEntity>)
}

@Dao
interface PuppetDao {
    @Query("SELECT * FROM puppets ORDER BY id ASC")
    fun observeAll(): Flow<List<PuppetEntity>>

    @Query("SELECT * FROM puppets WHERE id = :id")
    suspend fun getById(id: Long): PuppetEntity?

    @Query("SELECT COUNT(*) FROM puppets")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<PuppetEntity>)
}

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY type ASC, id ASC")
    fun observeAll(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun getById(id: Long): ProductEntity?

    @Query("SELECT COUNT(*) FROM products")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ProductEntity>)
}

@Dao
interface BookingDao {
    @Query("SELECT * FROM bookings ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<BookingEntity>>

    @Insert
    suspend fun insert(item: BookingEntity): Long
}

@Dao
interface HistoryFeedDao {
    @Query("SELECT * FROM history_feed ORDER BY id ASC")
    fun observeAll(): Flow<List<HistoryFeedEntity>>

    @Query("SELECT COUNT(*) FROM history_feed")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<HistoryFeedEntity>)
}

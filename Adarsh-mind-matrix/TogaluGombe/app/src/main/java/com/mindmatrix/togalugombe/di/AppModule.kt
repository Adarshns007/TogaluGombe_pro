package com.mindmatrix.togalugombe.di

import android.content.Context
import androidx.room.Room
import com.mindmatrix.togalugombe.data.local.AppDatabase
import com.mindmatrix.togalugombe.data.local.dao.BookingDao
import com.mindmatrix.togalugombe.data.local.dao.HistoryFeedDao
import com.mindmatrix.togalugombe.data.local.dao.PlayDao
import com.mindmatrix.togalugombe.data.local.dao.ProductDao
import com.mindmatrix.togalugombe.data.local.dao.PuppetDao
import com.mindmatrix.togalugombe.data.local.dao.SceneDao
import com.mindmatrix.togalugombe.data.repository.BookingRepositoryImpl
import com.mindmatrix.togalugombe.data.repository.HistoryFeedRepositoryImpl
import com.mindmatrix.togalugombe.data.repository.PlayRepositoryImpl
import com.mindmatrix.togalugombe.data.repository.ProductRepositoryImpl
import com.mindmatrix.togalugombe.data.repository.PuppetRepositoryImpl
import com.mindmatrix.togalugombe.data.repository.SceneRepositoryImpl
import com.mindmatrix.togalugombe.domain.repository.BookingRepository
import com.mindmatrix.togalugombe.domain.repository.HistoryFeedRepository
import com.mindmatrix.togalugombe.domain.repository.PlayRepository
import com.mindmatrix.togalugombe.domain.repository.ProductRepository
import com.mindmatrix.togalugombe.domain.repository.PuppetRepository
import com.mindmatrix.togalugombe.domain.repository.SceneRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .build()
                chain.proceed(request)
            }
            .retryOnConnectionFailure(true)
            .followRedirects(true)
            .build()
    }
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, AppDatabase.NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun providePlayDao(db: AppDatabase): PlayDao = db.playDao()
    @Provides fun provideSceneDao(db: AppDatabase): SceneDao = db.sceneDao()
    @Provides fun providePuppetDao(db: AppDatabase): PuppetDao = db.puppetDao()
    @Provides fun provideProductDao(db: AppDatabase): ProductDao = db.productDao()
    @Provides fun provideBookingDao(db: AppDatabase): BookingDao = db.bookingDao()
    @Provides fun provideHistoryFeedDao(db: AppDatabase): HistoryFeedDao = db.historyFeedDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds abstract fun bindPlayRepository(impl: PlayRepositoryImpl): PlayRepository
    @Binds abstract fun bindSceneRepository(impl: SceneRepositoryImpl): SceneRepository
    @Binds abstract fun bindPuppetRepository(impl: PuppetRepositoryImpl): PuppetRepository
    @Binds abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository
    @Binds abstract fun bindBookingRepository(impl: BookingRepositoryImpl): BookingRepository
    @Binds abstract fun bindHistoryFeedRepository(impl: HistoryFeedRepositoryImpl): HistoryFeedRepository
}

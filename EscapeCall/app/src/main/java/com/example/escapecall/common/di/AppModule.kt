package com.example.escapecall.common.di

import android.app.Application
import android.content.Context
import com.example.escapecall.data.dao.CallersDao
import com.example.escapecall.data.database.CallersDatabase
import com.example.escapecall.data.repository.CallersRepository
import com.example.escapecall.domain.model.CallersEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * AppModule provides dependencies for the application.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Provides the application context.
     *
     * @param application The application instance.
     * @return The application context.
     */
    @Provides
    @Singleton
    fun provideContext(application: Application): Context {
        return application.applicationContext
    }

    /**
     * Provides the CallersDao.
     *
     * @param database The CallersDatabase instance.
     * @return The CallersDao instance.
     */
    @Provides
    @Singleton
    fun provideCallersDao(database: CallersDatabase): CallersDao {
        return database.callersDao()
    }

    /**
     * Provides the CallersDatabase.
     *
     * @param context The application context.
     * @return The CallersDatabase instance.
     */
    @Provides
    @Singleton
    fun provideDatabase(context: Context): CallersDatabase {
        return CallersDatabase.getDatabase(context)
    }

    /**
     * Provides the CallersRepository.
     *
     * @param callersDao The CallersDao instance.
     * @return The CallersRepository instance.
     */
    @Provides
    @Singleton
    fun provideCallersRepository(callersDao: CallersDao): CallersRepository {
        return CallersRepository(callersDao)
    }

    /**
     * Provides the list of callers.
     *
     * @param callersRepository The CallersRepository instance.
     * @return The list of CallersEntity.
     */
    @Provides
    suspend fun provideCallersList(callersRepository: CallersRepository): MutableList<CallersEntity> {
        return callersRepository.getCallersList()
    }

    /**
     * Provides a caller by its ID.
     *
     * @param callersRepository The CallersRepository instance.
     * @param id The ID of the caller.
     * @return The CallersEntity instance.
     */
    @Provides
    suspend fun provideCallerById(callersRepository: CallersRepository, id: Int): CallersEntity? {
        return callersRepository.getCallerById(id)
    }
}
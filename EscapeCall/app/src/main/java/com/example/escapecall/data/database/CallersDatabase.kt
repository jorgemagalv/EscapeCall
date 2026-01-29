package com.example.escapecall.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.escapecall.data.dao.CallersDao
import com.example.escapecall.domain.model.CallersEntity

/**
 * CallersDatabase is the main database class that uses Room.
 * It defines the entities and the database version.
 */
@Database(entities = [CallersEntity::class], version = 1)
abstract class CallersDatabase : RoomDatabase() {

    /**
     * Abstract method to get the CallersDao.
     *
     * @return The instance of CallersDao.
     */
    abstract fun callersDao(): CallersDao

    companion object {
        @Volatile
        private var INSTANCE: CallersDatabase? = null

        /**
         * Gets the database instance.
         * If it does not exist, creates a new instance.
         *
         * @param context The application context.
         * @return The instance of CallersDatabase.
         */
        fun getDatabase(context: Context): CallersDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CallersDatabase::class.java,
                    "callers_database"
                ).build()
                INSTANCE = instance
                // return instance
                instance
            }
        }
    }
}
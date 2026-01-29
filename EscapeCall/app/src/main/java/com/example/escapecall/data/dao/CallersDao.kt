package com.example.escapecall.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.escapecall.domain.model.CallersEntity

/**
 * Data Access Object (DAO) for managing database operations related to callers.
 */
@Dao
interface CallersDao {

    /**
     * Inserts a new caller into the database.
     *
     * @param caller The caller entity to be inserted.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCaller(caller: CallersEntity)

    /**
     * Retrieves all the callers from the database.
     *
     * @return A list of all caller entities.
     */
    @Query("SELECT * FROM callers_table")
    suspend fun getCallersList(): MutableList<CallersEntity>

    /**
     * Retrieves the names of all callers from the database.
     *
     * @return A list of caller names.
     */
    @Query("SELECT caller_name FROM callers_table")
    suspend fun getCallerNames(): MutableList<String>

    /**
     * Retrieves a caller by its ID.
     *
     * @param callerId The ID of the caller to be retrieved.
     * @return The caller entity with the specified ID.
     */
    @Query("SELECT * FROM callers_table WHERE id = :callerId")
    suspend fun getCallerById(callerId: Int): CallersEntity

    /**
     * Retrieves a caller by its name.
     *
     * @param callerName The name of the caller to be retrieved.
     * @return The caller entity with the specified name.
     */
    @Query("SELECT * FROM callers_table WHERE caller_name = :callerName")
    suspend fun getCallerByName(callerName: String): CallersEntity

    /**
     * Deletes a caller from the database.
     *
     * @param callerId The ID of the caller to be deleted.
     */
    @Query("DELETE FROM callers_table WHERE id = :callerId")
    suspend fun deleteCaller(callerId: Int)
}
package com.example.escapecall.data.repository

import androidx.annotation.WorkerThread
import com.example.escapecall.data.dao.CallersDao
import com.example.escapecall.domain.model.CallersEntity
import javax.inject.Inject

/**
 * Repository for managing operations related to callers.
 *
 * @property callersDao The DAO for accessing caller data.
 */
class CallersRepository @Inject constructor(private val callersDao: CallersDao) {

    /**
     * Inserts a new caller into the database.
     *
     * @param caller The caller entity to be inserted.
     */
    @WorkerThread
    suspend fun insertCaller(caller: CallersEntity) {
        callersDao.insertCaller(caller)
    }

    /**
     * Retrieves the list of all callers.
     *
     * @return A mutable list of caller entities.
     */
    @WorkerThread
    suspend fun getCallersList(): MutableList<CallersEntity> {
        return callersDao.getCallersList()
    }

    /**
     * Retrieves only the names of the callers.
     *
     * @return A mutable list of caller names.
     */
    @WorkerThread
    suspend fun getCallerNames(): MutableList<String> {
        return callersDao.getCallerNames()
    }

    /**
     * Retrieves a caller by its ID.
     *
     * @param callerId The ID of the caller to be retrieved.
     * @return The caller entity with the specified ID.
     */
    @WorkerThread
    suspend fun getCallerById(callerId: Int): CallersEntity {
        return callersDao.getCallerById(callerId)
    }

    /**
     * Retrieves a caller by its name.
     *
     * @param callerName The name of the caller to be retrieved.
     * @return The caller entity with the specified name.
     */
    @WorkerThread
    suspend fun getCallerByName(callerName: String): CallersEntity {
        return callersDao.getCallerByName(callerName)
    }

    /**
     * Deletes a caller from the database.
     *
     * @param callerId The ID of the caller to be deleted.
     */
    @WorkerThread
    suspend fun deleteCaller(callerId: Int) {
        callersDao.deleteCaller(callerId)
    }
}
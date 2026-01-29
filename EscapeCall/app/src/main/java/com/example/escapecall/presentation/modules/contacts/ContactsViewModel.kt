package com.example.escapecall.presentation.modules.contacts

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escapecall.data.repository.CallersRepository
import com.example.escapecall.domain.model.CallersEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(private val callersRepository: CallersRepository) :
    ViewModel() {

    /**
     * MutableLiveData to hold the list of callers.
     */
    private val _contactsList = MutableLiveData<MutableList<CallersEntity>>()

    /**
     * LiveData to expose the list of callers.
     */
    val contactsList: LiveData<MutableList<CallersEntity>> = _contactsList

    /**
     * Gets all the callers from the database.
     *
     * @return A mutable list of CallersEntity.
     */
    fun getCallersData(): MutableList<CallersEntity> {
        var dataList = mutableListOf<CallersEntity>()
        viewModelScope.launch {
            val listOfData = callersRepository.getCallersList()
            _contactsList.postValue(listOfData)
            dataList = listOfData
        }
        return dataList
    }

    /**
     * Inserts a new caller into the database.
     *
     * @param caller The caller entity to be inserted.
     */
    fun insertCaller(caller: CallersEntity) {
        viewModelScope.launch {
            callersRepository.insertCaller(caller)
            val updatedList = callersRepository.getCallersList()
            _contactsList.postValue(updatedList)
        }
    }

    /**
     * Gets a caller by its ID.
     *
     * @param callerId The ID of the caller to retrieve.
     * @return LiveData containing the caller entity.
     */
    fun getCallerById(callerId: Int): LiveData<CallersEntity> {
        val caller = MutableLiveData<CallersEntity>()
        viewModelScope.launch {
            val callerData = callersRepository.getCallerById(callerId)
            caller.postValue(callerData)
        }
        return caller
    }

    /**
     * Updates an existing caller in the database.
     *
     * @param caller The caller entity to be updated.
     */
    fun updateCaller(caller: CallersEntity) {
        viewModelScope.launch {
            callersRepository.insertCaller(caller)
            val updatedList = callersRepository.getCallersList()
            _contactsList.postValue(updatedList)
        }
    }

    /**
     * Deletes a caller from the database.
     *
     * @param caller The caller entity to be deleted.
     */
    fun deleteCaller(caller: CallersEntity) {
        viewModelScope.launch {
            callersRepository.deleteCaller(caller.id)
            val updatedList = callersRepository.getCallersList()
            _contactsList.postValue(updatedList)
        }
    }

}
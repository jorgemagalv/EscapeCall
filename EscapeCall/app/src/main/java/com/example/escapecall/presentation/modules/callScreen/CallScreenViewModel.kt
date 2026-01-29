package com.example.escapecall.presentation.modules.callScreen

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escapecall.data.repository.CallersRepository
import com.example.escapecall.domain.model.CallersEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for managing the call screen logic.
 *
 * @property callersRepository The repository for accessing caller data.
 * @constructor Injects the CallersRepository into the ViewModel.
 */
@HiltViewModel
class CallScreenViewModel @Inject constructor(private val callersRepository: CallersRepository) :
    ViewModel() {

    /**
     * Gets a caller by their ID.
     *
     * @param callerId The ID of the caller.
     * @return A LiveData containing the caller entity.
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
     * Gets a caller by their name.
     *
     * @param callerName The name of the caller.
     * @return A LiveData containing the caller entity.
     */
    fun getCallerByName(callerName: String): LiveData<CallersEntity> {
        val caller = MutableLiveData<CallersEntity>()
        viewModelScope.launch {
            val callerData = callersRepository.getCallerByName(callerName)
            caller.postValue(callerData)
        }
        return caller
    }
}
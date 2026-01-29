package com.example.escapecall.presentation.modules.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escapecall.data.repository.CallersRepository
import com.example.escapecall.domain.model.CallersEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the main activity.
 * Manages the insertion of a list of default contacts into the database.
 *
 * @property callersRepository Repository to access contact data.
 */
@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val callersRepository: CallersRepository,
) : ViewModel() {

    /**
     * Inserts a list of default contacts into the database if the current list is empty.
     */
    fun insertCallersList() {
        viewModelScope.launch(Dispatchers.IO) {
            val isCallersEmpty = callersRepository.getCallersList().isEmpty()
            if (isCallersEmpty) {
                val callers = mutableListOf(
                    CallersEntity(callerName = "AAMama", callerPhone = "664 12 23 71", callerRingtone = "xiaomi", callerDefault = true),
                    CallersEntity(callerName = "Boss", callerPhone = "666 98 71 23", callerRingtone = "xiaomi", callerDefault = true),
                    CallersEntity(callerName = "Honey", callerPhone = "689 58 73 11", callerRingtone = "dexter", callerDefault = true),
                    CallersEntity(callerName = "WTF", callerPhone = "666 66 66 66", callerRingtone = "dexter", callerDefault = true)
                )
                for (caller in callers) {
                    callersRepository.insertCaller(caller)
                }
            }
        }
    }
}
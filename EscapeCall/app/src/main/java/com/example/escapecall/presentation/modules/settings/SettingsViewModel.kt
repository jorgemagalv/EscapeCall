package com.example.escapecall.presentation.modules.settings

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escapecall.data.repository.CallersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for managing the application's settings.
 *
 * @property callersRepository Repository for accessing contact data.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor(private val callersRepository: CallersRepository) :
    ViewModel() {

    /**
     * MutableLiveData to hold the list of caller names.
     */
    private val _callersNames = MutableLiveData<MutableList<String>>()

    /**
     * LiveData to expose the list of caller names.
     */
    val callersNames: LiveData<MutableList<String>> = _callersNames

    /**
     * Gets all the caller names from the database.
     *
     * @return A mutable list of caller names.
     */
    fun getCallersNames(): MutableList<String> {
        var namesList = mutableListOf<String>()
        viewModelScope.launch {
            val listOfNames = callersRepository.getCallerNames()
            _callersNames.postValue(listOfNames)
            namesList = listOfNames
        }
        return namesList
    }
}
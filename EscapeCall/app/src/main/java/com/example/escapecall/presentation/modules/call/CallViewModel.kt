package com.example.escapecall.presentation.modules.call

import androidx.lifecycle.ViewModel
import com.example.escapecall.data.repository.CallersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel for managing call-related logic.
 *
 * @property callersRepository The repository for accessing caller data.
 * @constructor Injects the CallersRepository into the ViewModel.
 */
@HiltViewModel
class CallViewModel @Inject constructor(private val callersRepository: CallersRepository) :
    ViewModel() {

}
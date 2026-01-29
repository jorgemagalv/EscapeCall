package com.example.escapecall.presentation.modules.auth

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.escapecall.databinding.ActivityAuthBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * AuthActivity is the activity responsible for handling user authentication.
 * It uses Data Binding to set up the view and Dagger Hilt for dependency injection.
 */
@AndroidEntryPoint
class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding

    /**
     * Method called when the activity is first created.
     * Sets up Data Binding and sets the content view.
     *
     * @param savedInstanceState If the activity is being re-initialized after previously being shut
     * down, this Bundle contains the data it most recently supplied in onSaveInstanceState(Bundle).
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
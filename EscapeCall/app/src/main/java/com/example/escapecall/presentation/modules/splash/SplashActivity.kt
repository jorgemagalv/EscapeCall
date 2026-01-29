package com.example.escapecall.presentation.modules.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.escapecall.R
import com.example.escapecall.presentation.modules.auth.AuthActivity
import com.example.escapecall.presentation.modules.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint

/**
 * SplashActivity is the entry point of the application.
 * It displays a splash screen and navigates to the appropriate activity based on the user's registration status.
 */
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    private val splashViewModel: SplashViewModel by viewModels()

    /**
     * Called when the activity is first created.
     * Sets up the layout and observes the registration status to navigate to the appropriate activity.
     *
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down
     * then this Bundle contains the data it most recently supplied in onSaveInstanceState(Bundle).
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        splashViewModel.isRegistered.observe(this) { isRegistered ->
            val destination = if (isRegistered) MainActivity::class.java else AuthActivity::class.java
            startActivity(Intent(this, destination))
            finish()
        }

        splashViewModel.initFlow()
    }
}

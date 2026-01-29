package com.example.escapecall.presentation.modules.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.escapecall.R
import com.example.escapecall.databinding.ActivityMainBinding
import com.example.escapecall.utils.PermissionUtils
import com.example.escapecall.common.infraestructure.SharedPreferences
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * MainActivity is the entry point of the application.
 * It sets up the navigation and handles user interactions.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainActivityViewModel by viewModels()

    @Inject
    lateinit var sharedPreferences: SharedPreferences

    /**
     * Called when the activity is first created.
     * Sets up the layout, navigation, and permissions.
     *
     * @param savedInstanceState If the activity is being re-initialized after previously being shut
     * down then this Bundle contains the data it most recently supplied in onSaveInstanceState(Bundle).
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val bottomNavigation = binding.bottomNavigationView
        val navBottomFragment =
            supportFragmentManager.findFragmentById(R.id.nav_bottom_fragment) as NavHostFragment

        val navBottomController = navBottomFragment.navController
        bottomNavigation.setupWithNavController(navBottomController)

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.logout -> {
                    showExitDialog()
                    true
                }

                else -> {
                    navBottomController.navigate(item.itemId)
                    true
                }
            }
        }

        viewModel.insertCallersList()

        if (PermissionUtils.checkAndRequestExactAlarmPermission(this) &&
            PermissionUtils.checkAndRequestOverlayPermission(this)
        ) {
        }
    }

    /**
     * Shows a dialog to confirm the user's intention to log out.
     * Clears the current login data if the user confirms, but maintains
     * the registered data.
     */
    private fun showExitDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.exit_dialog_title))
            .setMessage(getString(R.string.exit_dialog_message))
            .setPositiveButton(getString(R.string.logout)) { _, _ ->
                sharedPreferences.clearCurrentLoginData()
                finish()
            }
            .setNegativeButton(getString(R.string.cancel)) { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}
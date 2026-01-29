package com.example.escapecall.presentation.modules.callScreen

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.escapecall.databinding.ActivityCallScreenBinding
import com.example.escapecall.domain.model.CallersEntity
import dagger.hilt.android.AndroidEntryPoint

/**
 * Activity that handles the call screen functionality.
 */
@AndroidEntryPoint
class CallScreenActivity : AppCompatActivity() {

    /**
     * Binding object for the activity's layout.
     */
    private lateinit var binding: ActivityCallScreenBinding

    /**
     * ViewModel for managing call screen data.
     */
    private val viewModel: CallScreenViewModel by viewModels()

    /**
     * MediaPlayer for playing the caller's ringtone.
     */
    private lateinit var mediaPlayer: MediaPlayer

    /**
     * Called when the activity is starting.
     *
     * @param savedInstanceState If the activity is being re-initialized after previously being shut
     * down then this Bundle contains the data it most recently supplied in onSaveInstanceState(Bundle).
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCallScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val callerId = intent.getIntExtra("CALLER_ID", -1)
        val callerName = intent.getStringExtra("CALLER_NAME")

        if (callerId != -1) {
            viewModel.getCallerById(callerId).observe(this) { callerEntity ->
                callerEntity?.let { caller ->
                    setupCallScreen(caller)
                }
            }
        } else if (callerName != null) {
            viewModel.getCallerByName(callerName).observe(this) { callerEntity ->
                callerEntity?.let { caller ->
                    setupCallScreen(caller)
                }
            }
        }
    }

    /**
     * Sets up the call screen with the caller's information.
     *
     * @param caller The caller entity containing the caller's information.
     */
    private fun setupCallScreen(caller: CallersEntity) {
        binding.tvCallerName.text = caller.callerName
        binding.tvCallerNumber.text = caller.callerPhone

        val ringtoneUri = Uri.parse("android.resource://$packageName/raw/${caller.callerRingtone}")
        mediaPlayer = MediaPlayer().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_NOTIFICATION_RINGTONE)
                    .build()
            )
            setDataSource(this@CallScreenActivity, ringtoneUri)
            prepare()
            start()
        }

        binding.btnPickUp.setOnClickListener {
            mediaPlayer.stop()
        }

        binding.btnHangUp.setOnClickListener {
            mediaPlayer.stop()
            mediaPlayer.release()
            finishAffinity() // Closes all activities of the application
        }
    }

    /**
     * Called when the activity is destroyed.
     */
    override fun onDestroy() {
        super.onDestroy()
        if (::mediaPlayer.isInitialized) {
            mediaPlayer.release()
        }
    }
}
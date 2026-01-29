package com.example.escapecall.presentation.modules.settings

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.escapecall.presentation.modules.callScreen.CallScreenActivity
import com.example.escapecall.utils.PermissionUtils

/**
 * BroadcastReceiver that handles the reception of a scheduled call.
 */
class CallReceiver : BroadcastReceiver() {

    /**
     * Called when the BroadcastReceiver is receiving an Intent broadcast.
     *
     * @param context The Context in which the receiver is running.
     * @param intent The Intent being received.
     */
    override fun onReceive(context: Context, intent: Intent) {
        if (PermissionUtils.checkAndRequestOverlayPermission(context)) {
            val callerName = intent.getStringExtra("CALLER_NAME")
            val callIntent = Intent(context, CallScreenActivity::class.java).apply {
                putExtra("CALLER_NAME", callerName)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                callIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            pendingIntent.send()
        }
    }
}
package com.example.escapecall.utils

import android.app.AlarmManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import com.example.escapecall.R

/**
 * Utility object for handling permission checks and requests.
 */
object PermissionUtils {

    /**
     * Checks and requests the exact alarm permission if needed.
     *
     * @param context The context to use for checking and requesting the permission.
     * @return True if the permission is already granted or not needed, false otherwise.
     */
    fun checkAndRequestExactAlarmPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            if (!alarmManager.canScheduleExactAlarms()) {
                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                    data = Uri.parse("package:${context.packageName}")
                }
                context.startActivity(intent)
                Toast.makeText(context,
                    context.getString(R.string.please_grant_exact_alarm_permission), Toast.LENGTH_LONG).show()
                false
            } else {
                true
            }
        } else {
            true
        }
    }

    /**
     * Checks and requests the overlay permission if needed.
     *
     * @param context The context to use for checking and requesting the permission.
     * @return True if the permission is already granted or not needed, false otherwise.
     */
    fun checkAndRequestOverlayPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(context)) {
            val overlayIntent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:${context.packageName}")
            ).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(overlayIntent)
            Toast.makeText(context,
                context.getString(R.string.please_grant_overlay_permission), Toast.LENGTH_LONG).show()
            false
        } else {
            true
        }
    }
}
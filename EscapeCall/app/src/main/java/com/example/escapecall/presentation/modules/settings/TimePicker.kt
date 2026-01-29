package com.example.escapecall.presentation.modules.settings

import android.app.Dialog
import android.app.TimePickerDialog
import android.content.Context
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.TimePicker
import androidx.fragment.app.DialogFragment
import com.example.escapecall.R

/**
 * A DialogFragment that displays a time picker dialog.
 *
 * @property listener A lambda function that receives the selected time as a formatted string.
 */
class TimePicker(val listener: (String) -> Unit) : DialogFragment(), TimePickerDialog.OnTimeSetListener {

    /**
     * Creates and returns the time picker dialog.
     *
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     * @return A new instance of TimePickerDialog.
     */
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val calendar: Calendar = Calendar.getInstance()
        val hour: Int = calendar.get(Calendar.HOUR_OF_DAY)
        val minute: Int = calendar.get(Calendar.MINUTE)
        val dialog = TimePickerDialog(activity as Context, R.style.TimePicker, this, hour, minute, true)
        return dialog
    }

    /**
     * Called when the user sets the time in the time picker dialog.
     *
     * @param view The view associated with this listener.
     * @param hourOfDay The hour that was set.
     * @param minute The minute that was set.
     */
    override fun onTimeSet(view: TimePicker?, hourOfDay: Int, minute: Int) {
        val formattedHour = String.format("%02d", hourOfDay)
        val formattedMinute = String.format("%02d", minute)
        val formattedTime = "$formattedHour:$formattedMinute"
        listener(formattedTime)
    }
}
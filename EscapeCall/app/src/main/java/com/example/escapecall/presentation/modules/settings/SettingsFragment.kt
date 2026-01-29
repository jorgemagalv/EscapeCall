package com.example.escapecall.presentation.modules.settings

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.escapecall.R
import com.example.escapecall.databinding.FragmentSettingsBinding
import com.example.escapecall.domain.model.CallersAdapter
import com.example.escapecall.utils.PermissionUtils
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar
import javax.inject.Inject

/**
 * Fragment for managing the application's settings.
 */
@AndroidEntryPoint
class SettingsFragment : Fragment(), AdapterView.OnItemClickListener {

    /**
     * Binding object for the fragment's layout.
     */
    private lateinit var binding: FragmentSettingsBinding

    /**
     * ViewModel for managing settings data.
     */
    private val viewModel: SettingsViewModel by viewModels()

    /**
     * Adapter for displaying caller names.
     */
    @Inject
    lateinit var callersAdapter: CallersAdapter

    /**
     * The selected caller name.
     */
    private var selectedCallerName: String? = null

    /**
     * The selected time for scheduling a call.
     */
    private var selectedTime: String? = null

    /**
     * Creates and returns the view hierarchy associated with the fragment.
     *
     * @param inflater The LayoutInflater object that can be used to inflate any views in the fragment.
     * @param container If non-null, this is the parent view that the fragment's UI should be attached to.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     * @return The view for the fragment's UI, or null.
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Called immediately after onCreateView has returned, but before any saved state has been restored in to the view.
     *
     * @param view The view returned by onCreateView.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etTimer.setOnClickListener { showTimePickerDialog() }

        val callersList = viewModel.getCallersNames()

        viewModel.callersNames.observe(viewLifecycleOwner) { callersNames ->
            callersAdapter.setCallers(callersNames)
            binding.autoCompleteTextView.setAdapter(callersAdapter)
        }

        binding.autoCompleteTextView.onItemClickListener = this

        binding.btnMainCall.setOnClickListener {
            if (selectedCallerName != null && selectedTime != null) {
                if (PermissionUtils.checkAndRequestOverlayPermission(requireContext())) {
                    scheduleCall()
                    requireActivity().moveTaskToBack(true)
                }
            } else {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.please_select_a_caller_and_a_time),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    /**
     * Shows the time picker dialog.
     */
    private fun showTimePickerDialog() {
        val timePicker = TimePicker { time ->
            onTimeSelected(time)
        }
        timePicker.show(parentFragmentManager, getString(R.string.time))
    }

    /**
     * Called when a time is selected from the time picker dialog.
     *
     * @param time The selected time as a string.
     */
    private fun onTimeSelected(time: String) {
        selectedTime = time
        binding.etTimer.setText(time)
    }

    /**
     * Called when an item in the dropdown menu is clicked.
     *
     * @param parent The AdapterView where the click happened.
     * @param view The view within the AdapterView that was clicked.
     * @param position The position of the view in the adapter.
     * @param id The row id of the item that was clicked.
     */
    override fun onItemClick(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        selectedCallerName = parent?.getItemAtPosition(position).toString()
    }

    /**
     * Schedules a call at the selected time.
     */
    private fun scheduleCall() {
        if (PermissionUtils.checkAndRequestExactAlarmPermission(requireContext())) {
            val alarmManager =
                requireContext().getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(requireContext(), CallReceiver::class.java).apply {
                putExtra("CALLER_NAME", selectedCallerName)
            }
            val pendingIntent = PendingIntent.getBroadcast(
                requireContext(),
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val calendar = Calendar.getInstance().apply {
                val timeParts = selectedTime!!.split(":")
                set(Calendar.HOUR_OF_DAY, timeParts[0].toInt())
                set(Calendar.MINUTE, timeParts[1].toInt())
                set(Calendar.SECOND, 0)
            }

            try {
                alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.timeInMillis, pendingIntent)
            } catch (e: SecurityException) {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.can_t_schedule_a_exact_alarm_please_grant_permission),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

}
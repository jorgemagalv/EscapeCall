package com.example.escapecall.presentation.modules.call

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.escapecall.databinding.FragmentCallBinding
import com.example.escapecall.presentation.modules.callScreen.CallScreenActivity
import dagger.hilt.android.AndroidEntryPoint

/**
 * A Fragment that handles the call functionality.
 */
@AndroidEntryPoint
class CallFragment : Fragment() {

    /**
     * Binding object for the fragment's layout.
     */
    private lateinit var binding: FragmentCallBinding

    /**
     * Called to have the fragment instantiate its user interface view.
     *
     * @param inflater The LayoutInflater object that can be used to inflate any views in the fragment.
     * @param container If non-null, this is the parent view that the fragment's UI should be attached to.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     * @return Return the View for the fragment's UI, or null.
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCallBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Called immediately after onCreateView has returned, but before any saved state has been restored in to the view.
     *
     * @param view The View returned by onCreateView.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set a click listener on the call button to start the CallScreenActivity
        binding.btnMainCall.setOnClickListener {
            val intent = Intent(requireContext(), CallScreenActivity::class.java).apply {
                putExtra("CALLER_ID", 1)
            }
            startActivity(intent)
        }
    }

}
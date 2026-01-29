package com.example.escapecall.presentation.modules.contacts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.escapecall.R
import com.example.escapecall.databinding.FragmentEditContactBinding
import com.example.escapecall.domain.model.CallersEntity
import dagger.hilt.android.AndroidEntryPoint

/**
 * Fragment for editing an existing contact.
 */
@AndroidEntryPoint
class EditContactFragment : Fragment() {

    /**
     * Binding object for the fragment's layout.
     */
    private lateinit var binding: FragmentEditContactBinding

    /**
     * ViewModel for managing contact data.
     */
    private val viewModel: ContactsViewModel by viewModels()

    /**
     * Creates and returns the view hierarchy associated with the fragment.
     *
     * @param inflater The LayoutInflater object that can be used to inflate any views in the fragment.
     * @param container If non-null, this is the parent view that the fragment's UI should be attached to.
     * @param savedInstanceState If non-null, this fragment is being re-constructed from a previous saved state as given here.
     * @return The view for the fragment's UI, or null.
     */
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentEditContactBinding.inflate(inflater, container, false)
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

        val contact = arguments?.getSerializable("contact") as? CallersEntity

        if (contact != null) {
            setupToneDropdown()
            val callerInfo = viewModel.getCallersData()

            with(binding) {
                etContactName.setText(contact.callerName)
                etContactNumber.setText(contact.callerPhone)
                autoCompleteTextViewAdd.setText(contact.callerRingtone, false)

                btnSaveContact.setOnClickListener {
                    val updatedName = etContactName.text.toString()
                    val updatedNumber = etContactNumber.text.toString()
                    val updatedTone = autoCompleteTextViewAdd.text.toString()

                    if (updatedName.isNotEmpty() && updatedNumber.isNotEmpty() && updatedTone.isNotEmpty()) {
                        val updatedCaller = contact.copy(
                            callerName = updatedName,
                            callerPhone = updatedNumber,
                            callerRingtone = updatedTone
                        )
                        viewModel.updateCaller(updatedCaller)
                        Toast.makeText(
                            requireContext(),
                            getString(R.string.contact_updated), Toast.LENGTH_SHORT
                        ).show()
                        findNavController().popBackStack()
                    } else {
                        Toast.makeText(
                            requireContext(),
                            getString(R.string.please_complete_all_the_fields),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                btnCancelSaveContact.setOnClickListener {
                    findNavController().popBackStack()
                }
            }
        } else {
            Toast.makeText(
                requireContext(),
                getString(R.string.can_t_find_the_contact), Toast.LENGTH_SHORT
            ).show()
            findNavController().popBackStack()
        }
    }

    /**
     * Sets up the tone dropdown menu.
     */
    private fun setupToneDropdown() {
        viewModel.contactsList.observe(viewLifecycleOwner) { callers ->
            val tones = callers.map { it.callerRingtone }.distinct()
            val adapter =
                ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, tones)
            binding.autoCompleteTextViewAdd.setAdapter(adapter)
        }
    }
}
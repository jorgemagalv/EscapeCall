package com.example.escapecall.presentation.modules.contacts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.escapecall.R
import com.example.escapecall.databinding.ItemContactsBinding
import com.example.escapecall.domain.model.CallersEntity

/**
 * Adapter for displaying a list of contacts in a RecyclerView.
 *
 * @property contactsList List of contacts to display.
 * @property viewModel ViewModel for managing contact data.
 */
class ContactsViewAdapter(
    private var contactsList: MutableList<CallersEntity>,
    private val viewModel: ContactsViewModel
) : RecyclerView.Adapter<ContactsViewAdapter.ViewHolder>() {

    /**
     * Creates a new ViewHolder to hold the view for each contact item.
     *
     * @param parent The parent ViewGroup into which the new view will be added.
     * @param viewType The view type of the new view.
     * @return A new ViewHolder that holds a view for each contact item.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemContactsBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    /**
     * Binds the data to the ViewHolder for the specified position.
     *
     * @param holder The ViewHolder to bind the data to.
     * @param position The position of the item within the adapter's data set.
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(contactsList[position])
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     *
     * @return The total number of items in this adapter.
     */
    override fun getItemCount() = contactsList.size

    /**
     * Updates the list of contacts and notifies the adapter of the data change.
     *
     * @param newCallersList The new list of contacts to display.
     */
    fun updateList(newCallersList: List<CallersEntity>) {
        contactsList.clear()
        contactsList.addAll(newCallersList)
        notifyDataSetChanged()
    }

    /**
     * ViewHolder class for holding the view for each contact item.
     *
     * @property binding The binding object for the contact item view.
     */
    inner class ViewHolder(private val binding: ItemContactsBinding) :
        RecyclerView.ViewHolder(binding.root) {

        /**
         * Binds the contact data to the view.
         *
         * @param contact The contact data to bind to the view.
         */
        fun bind(contact: CallersEntity) {
            with(binding) {
                tvContactName.text = contact.callerName
                tvContactNumber.text = contact.callerPhone
                tvContactTone.text = contact.callerRingtone

                btnEdit.setOnClickListener {
                    viewModel.getCallerById(contact.id)
                        .observe(binding.root.findNavController().currentBackStackEntry!!) { selectedContact ->
                            if (selectedContact != null) {
                                val bundle = Bundle().apply {
                                    putSerializable("contact", selectedContact)
                                }
                                binding.root.findNavController().navigate(
                                    R.id.action_fragmentContacts_to_editContactFragment,
                                    bundle
                                )
                            } else {
                                Toast.makeText(
                                    binding.root.context,
                                    binding.root.context.getString(R.string.contact_was_not_found),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                }

                btnDelete.setOnClickListener {
                    if (!contact.callerDefault) {
                        AlertDialog.Builder(binding.root.context)
                            .setTitle(binding.root.context.getString(R.string.confirm_deletion))
                            .setMessage(binding.root.context.getString(R.string.are_you_sure_that_you_wish_to_delete_this_contact))
                            .setPositiveButton(binding.root.context.getString(R.string.yes)) { _, _ ->
                                viewModel.deleteCaller(contact)
                                Toast.makeText(
                                    binding.root.context,
                                    binding.root.context.getString(R.string.contact_deleted),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .setNegativeButton(binding.root.context.getString(R.string.no), null)
                            .show()
                    } else {
                        Toast.makeText(
                            binding.root.context,
                            binding.root.context.getString(R.string.this_particular_contact_cannot_be_deleted),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }
}
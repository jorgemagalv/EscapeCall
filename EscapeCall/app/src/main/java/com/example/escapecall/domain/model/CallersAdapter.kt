package com.example.escapecall.domain.model

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.escapecall.R
import javax.inject.Inject

/**
 * Adapter for displaying a list of caller names.
 *
 * @constructor Creates an adapter for the given context.
 * @param context The context in which the adapter is running.
 */
class CallersAdapter @Inject constructor(context: Context) : ArrayAdapter<String>(context, 0) {

    /**
     * Provides a view for an adapter's item.
     *
     * @param position The position of the item within the adapter's data set.
     * @param convertView The old view to reuse, if possible.
     * @param parent The parent that this view will eventually be attached to.
     * @return A view corresponding to the data at the specified position.
     */
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.callers_list, parent, false)
        val caller = getItem(position)
        view.findViewById<TextView>(R.id.textView).text = caller
        return view
    }

    /**
     * Provides a view for the drop-down menu.
     *
     * @param position The position of the item within the adapter's data set.
     * @param convertView The old view to reuse, if possible.
     * @param parent The parent that this view will eventually be attached to.
     * @return A view corresponding to the data at the specified position.
     */
    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return getView(position, convertView, parent)
    }

    /**
     * Sets the list of caller names to be displayed by the adapter.
     *
     * @param callersNames The list of caller names.
     */
    fun setCallers(callersNames: MutableList<String>?) {
        clear()
        if (callersNames != null) {
            addAll(callersNames)
        }
        notifyDataSetChanged()
    }
}
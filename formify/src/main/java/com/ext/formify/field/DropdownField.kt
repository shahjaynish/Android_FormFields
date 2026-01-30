package com.ext.formify.field

import android.content.Context
import android.view.View
import android.widget.ArrayAdapter
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputLayout

class DropdownField(
    id: String,
    label: String,
    val options: List<String>
) : FormField<String>(id, label) {

    private lateinit var inputLayout: TextInputLayout

    override fun render(context: Context): View {
        inputLayout = TextInputLayout(context).apply {
            hint = label
        }

        val dropdown = MaterialAutoCompleteTextView(context)
        dropdown.setAdapter(
            ArrayAdapter(context, android.R.layout.simple_list_item_1, options)
        )

        dropdown.setOnItemClickListener { _, _, position, _ ->
            value = options[position]
            clearError()
        }

        inputLayout.addView(dropdown)
        rootView = inputLayout
        return inputLayout
    }

    override fun validate(): List<String> {
        return if (value.isNullOrBlank())
            listOf("Please select $label")
        else emptyList()
    }

    override fun showError(error: String) {
        inputLayout.error = error
    }

    override fun clearError() {
        inputLayout.error = null
    }
}

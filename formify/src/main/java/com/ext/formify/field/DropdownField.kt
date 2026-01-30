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

    override fun render(context: Context): View {
        val layout = TextInputLayout(context).apply {
            hint = label
        }

        val dropdown = MaterialAutoCompleteTextView(context)
        dropdown.setAdapter(
            ArrayAdapter(context, android.R.layout.simple_list_item_1, options)
        )

        dropdown.setOnItemClickListener { _, _, position, _ ->
            value = options[position]
        }

        layout.addView(dropdown)
        return layout
    }

    override fun validate(): List<String> {
        return if (value.isNullOrBlank()) listOf("Please select $label") else emptyList()
    }
}

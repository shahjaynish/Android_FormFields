package com.ext.formify.field

import android.content.Context
import android.view.View
import com.google.android.material.checkbox.MaterialCheckBox

class CheckboxField(
    id: String,
    label: String
) : FormField<Boolean>(id, label) {

    override fun render(context: Context): View {
        val checkbox = MaterialCheckBox(context).apply {
            text = label
            isChecked = value ?: false
            setOnCheckedChangeListener { _, checked ->
                value = checked
            }
        }
        return checkbox
    }

    override fun validate(): List<String> = emptyList()
}

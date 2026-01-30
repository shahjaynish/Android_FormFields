package com.ext.formify.field

import android.content.Context
import android.view.View
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.text.SimpleDateFormat
import java.util.*

class DateField(
    id: String,
    label: String
) : FormField<Long>(id, label) {

    override fun render(context: Context): View {
        val layout = TextInputLayout(context).apply {
            hint = label
        }

        val editText = TextInputEditText(context).apply {
            isFocusable = false
        }

        editText.setOnClickListener {
            val picker = MaterialDatePicker.Builder.datePicker().build()
            picker.show((context as androidx.fragment.app.FragmentActivity).supportFragmentManager, "DATE")

            picker.addOnPositiveButtonClickListener {
                value = it
                editText.setText(
                    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(it))
                )
            }
        }

        layout.addView(editText)
        return layout
    }

    override fun validate(): List<String> {
        return if (value == null) listOf("Please select $label") else emptyList()
    }
}

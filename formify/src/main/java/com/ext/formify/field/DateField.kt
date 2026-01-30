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

    private lateinit var inputLayout: TextInputLayout

    override fun render(context: Context): View {
        inputLayout = TextInputLayout(context).apply {
            hint = label
        }

        val editText = TextInputEditText(context).apply {
            isFocusable = false
        }

        editText.setOnClickListener {
            val picker = MaterialDatePicker.Builder.datePicker().build()
            picker.show(
                (context as androidx.fragment.app.FragmentActivity).supportFragmentManager,
                "DATE_PICKER"
            )

            picker.addOnPositiveButtonClickListener {
                value = it
                editText.setText(
                    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(it))
                )
                clearError()
            }
        }

        inputLayout.addView(editText)
        rootView = inputLayout
        return inputLayout
    }

    override fun validate(): List<String> {
        return if (value == null)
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

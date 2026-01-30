package com.ext.formify.field

import android.content.Context
import android.view.View
import androidx.core.widget.addTextChangedListener
import com.ext.formify.validation.Validator
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class TextField(
    id: String,
    label: String,
    private val validators: List<Validator<String>> = emptyList()
) : FormField<String>(id, label) {

    private lateinit var inputLayout: TextInputLayout

    override fun render(context: Context): View {
        inputLayout = TextInputLayout(context).apply {
            hint = label
        }

        val editText = TextInputEditText(context)
        editText.addTextChangedListener {
            value = it?.toString()
            clearError()
        }

        inputLayout.addView(editText)
        rootView = inputLayout
        return inputLayout
    }

    override fun validate(): List<String> {
        val errors = mutableListOf<String>()
        validators.forEach {
            val result = it.validate(value)
            if (!result.isValid) errors.add(result.errorMessage)
        }
        return errors
    }

    override fun showError(error: String) {
        inputLayout.error = error
    }

    override fun clearError() {
        inputLayout.error = null
    }
}

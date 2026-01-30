package com.ext.formify.field

import android.content.Context
import android.view.View
import com.ext.formify.validation.Validator
import androidx.core.widget.addTextChangedListener
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout


class TextField(
    id: String,
    label: String,
    private val validators: List<Validator<String>> = emptyList()
) : FormField<String>(id, label) {

    override fun render(context: Context): View {
        val inputLayout = TextInputLayout(context).apply {
            hint = label
        }

        val editText = TextInputEditText(context)
        editText.setText(value ?: "")

        editText.addTextChangedListener {
            value = it?.toString()
        }

        inputLayout.addView(editText)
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
}

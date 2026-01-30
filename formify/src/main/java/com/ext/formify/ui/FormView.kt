package com.ext.formify.ui

import android.content.Context
import android.widget.LinearLayout
import com.ext.formify.callback.FormSubmitListener
import com.ext.formify.field.FormField

class FormView(
    private val context: Context,
    private val container: LinearLayout
) {

    private val fields = mutableListOf<FormField<*>>()

    fun addField(field: FormField<*>) {
        fields.add(field)
        container.addView(field.render(context))
    }

    fun submit(listener: FormSubmitListener) {
        val errors = mutableMapOf<String, List<String>>()
        val data = mutableMapOf<String, Any?>()

        fields.forEach { field ->
            field.clearError()
            val fieldErrors = field.validate()

            if (fieldErrors.isNotEmpty()) {
                field.showError(fieldErrors.first()) // 👈 inline error
                errors[field.id] = fieldErrors
            } else {
                data[field.id] = field.value
            }
        }

        if (errors.isEmpty()) {
            listener.onSuccess(data)
        } else {
            listener.onError(errors)
        }
    }
}

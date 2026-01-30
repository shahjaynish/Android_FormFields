package com.ext.formify.ui

import com.ext.formify.callback.FormSubmitListener
import com.ext.formify.field.FormField

class FormView {

    private val fields = mutableListOf<FormField<*>>()

    fun addField(field: FormField<*>) {
        fields.add(field)
    }

    fun submit(listener: FormSubmitListener) {
        val errors = mutableMapOf<String, List<String>>()
        val data = mutableMapOf<String, Any?>()

        fields.forEach { field ->
            val validationErrors = field.validate()
            if (validationErrors.isNotEmpty()) {
                errors[field.id] = validationErrors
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

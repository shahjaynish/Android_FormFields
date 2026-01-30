package com.ext.formify.field

import com.ext.formify.validation.Validator

class TextField(
    id: String,
    label: String,
    private val validators: List<Validator<String>> = emptyList()
) : FormField<String>(id, label) {

    override fun validate(): List<String> {
        val errors = mutableListOf<String>()
        validators.forEach { validator ->
            val result = validator.validate(value)
            if (!result.isValid) {
                errors.add(result.errorMessage)
            }
        }
        return errors
    }
}

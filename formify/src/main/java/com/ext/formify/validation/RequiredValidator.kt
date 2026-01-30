package com.ext.formify.validation

import com.ext.formify.model.ValidationResult

class RequiredValidator(
    private val message: String = "This field is required"
) : Validator<String> {

    override fun validate(value: String?): ValidationResult {
        return if (value.isNullOrBlank()) {
            ValidationResult(false, message)
        } else {
            ValidationResult(true)
        }
    }
}

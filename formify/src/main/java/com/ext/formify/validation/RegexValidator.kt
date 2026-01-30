package com.ext.formify.validation

import com.ext.formify.model.ValidationResult

class RegexValidator(
    private val regex: Regex,
    private val message: String
) : Validator<String> {

    override fun validate(value: String?): ValidationResult {
        return if (value != null && regex.matches(value)) {
            ValidationResult(true)
        } else {
            ValidationResult(false, message)
        }
    }
}

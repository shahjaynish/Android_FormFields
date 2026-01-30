package com.ext.formify.validation

import com.ext.formify.model.ValidationResult

class LengthValidator(
    private val min: Int = 0,
    private val max: Int = Int.MAX_VALUE,
    private val message: String = "Invalid length"
) : Validator<String> {

    override fun validate(value: String?): ValidationResult {
        val length = value?.length ?: 0
        return if (length in min..max) {
            ValidationResult(true)
        } else {
            ValidationResult(false, message)
        }
    }
}

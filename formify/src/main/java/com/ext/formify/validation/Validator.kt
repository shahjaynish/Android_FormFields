package com.ext.formify.validation

import com.ext.formify.model.ValidationResult

interface Validator<T> {
    fun validate(value: T?): ValidationResult
}

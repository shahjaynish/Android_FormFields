package com.ext.formify.model

data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String = ""
)

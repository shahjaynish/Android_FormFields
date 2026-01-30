package com.ext.formify.field

abstract class FormField<T>(
    val id: String,
    val label: String,
    var value: T? = null
) {
    abstract fun validate(): List<String>
}

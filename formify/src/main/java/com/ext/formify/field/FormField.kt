package com.ext.formify.field

import android.content.Context
import android.view.View

abstract class FormField<T>(
    val id: String,
    val label: String,
    var value: T? = null
) {
    abstract fun validate(): List<String>

    // 👇 NEW
    abstract fun render(context: Context): View
}

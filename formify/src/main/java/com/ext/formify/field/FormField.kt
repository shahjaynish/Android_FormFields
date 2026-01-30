package com.ext.formify.field

import android.content.Context
import android.view.View

abstract class FormField<T>(
    val id: String,
    val label: String,
    var value: T? = null
) {
    protected lateinit var rootView: View

    abstract fun render(context: Context): View
    abstract fun validate(): List<String>

    open fun showError(error: String) {}
    open fun clearError() {}
}

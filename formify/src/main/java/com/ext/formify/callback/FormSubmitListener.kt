package com.ext.formify.callback

interface FormSubmitListener {
    fun onSuccess(data: Map<String, Any?>)
    fun onError(errors: Map<String, List<String>>)
}

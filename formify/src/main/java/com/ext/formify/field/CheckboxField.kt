package com.ext.formify.field

class CheckboxField(
    id: String,
    label: String
) : FormField<Boolean>(id, label) {

    override fun validate(): List<String> {
        return emptyList()
    }
}

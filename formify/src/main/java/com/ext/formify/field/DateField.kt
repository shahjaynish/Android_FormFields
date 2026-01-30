package com.ext.formify.field

class DateField(
    id: String,
    label: String
) : FormField<Long>(id, label) {

    override fun validate(): List<String> {
        return if (value == null) {
            listOf("Please select $label")
        } else {
            emptyList()
        }
    }
}

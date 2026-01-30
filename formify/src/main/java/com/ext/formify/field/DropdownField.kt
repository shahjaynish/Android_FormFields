package com.ext.formify.field

class DropdownField(
    id: String,
    label: String,
    val options: List<String>
) : FormField<String>(id, label) {

    override fun validate(): List<String> {
        return if (value.isNullOrBlank()) {
            listOf("Please select $label")
        } else {
            emptyList()
        }
    }
}

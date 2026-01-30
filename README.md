## Formify – Dynamic Form Builder for Android (Kotlin)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)
---

Formify is a lightweight, extensible Android form builder library written in Kotlin that helps you create dynamic forms with Material UI, built-in validation, and clean submit callbacks — all with minimal boilerplate.

---

### Features

- Auto-generated Material Design UI
- Multiple field types (Text, Dropdown, Date, Checkbox)
- Built-in validation system
- Inline error messages (Material style)
- Simple submit callbacks
- Clean & extensible architecture
- No XML needed for fields
- Works with existing Android Views

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
### Add Dependency
```
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_DynamicFormBuilder:1.0.0'
	}
```

---

### Basic Usage

XML
```xml
<LinearLayout
    android:id="@+id/formContainer"
    android:orientation="vertical"
    android:padding="16dp"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"/>

<Button
    android:id="@+id/btnSubmit"
    android:text="Submit"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"/>
```

Create and render a form
```kotlin
val container = findViewById<LinearLayout>(R.id.formContainer)
val formView = FormView(this, container)

formView.addField(
    TextField(
        id = "email",
        label = "Email",
        validators = listOf(
            RequiredValidator("Email is required")
        )
    )
)

formView.addField(
    DropdownField(
        id = "gender",
        label = "Gender",
        options = listOf("Male", "Female", "Other")
    )
)

formView.addField(
    DateField(
        id = "dob",
        label = "Date of Birth"
    )
)

formView.addField(
    CheckboxField(
        id = "terms",
        label = "Accept Terms"
    )
)
```

Handle form submission
```kotlin
btnSubmit.setOnClickListener {
    formView.submit(object : FormSubmitListener {

        override fun onSuccess(data: Map<String, Any?>) {
            // All fields valid
            println(data)
        }

        override fun onError(errors: Map<String, List<String>>) {
            // Validation errors per field
            println(errors)
        }
    })
}
```
**Inline Validation Errors**

- Errors are shown directly under fields
- Errors automatically clear when the user updates input
- Uses Material TextInputLayout.error

No extra configuration needed 

### Creating Custom Validators
```kotlin
class EmailValidator : Validator<String> {

    override fun validate(value: String?): ValidationResult {
        return if (value != null && value.contains("@")) {
            ValidationResult(true)
        } else {
            ValidationResult(false, "Invalid email address")
        }
    }
}
```

Usage:
```kotlin
TextField(
    "email",
    "Email",
    validators = listOf(EmailValidator())
)
```

---

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

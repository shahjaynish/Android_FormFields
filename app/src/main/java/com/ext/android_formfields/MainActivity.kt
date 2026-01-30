package com.ext.android_formfields

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ext.formify.callback.FormSubmitListener
import com.ext.formify.field.CheckboxField
import com.ext.formify.field.DateField
import com.ext.formify.field.DropdownField
import com.ext.formify.field.TextField
import com.ext.formify.ui.FormView
import com.ext.formify.validation.RequiredValidator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val formView = FormView()

        val emailField = TextField(
            id = "email",
            label = "Email",
            validators = listOf(
                RequiredValidator("Email is required")
            )
        )

        val genderField = DropdownField(
            id = "gender",
            label = "Gender",
            options = listOf("Male", "Female", "Other")
        )

        val dobField = DateField(
            id = "dob",
            label = "Date of Birth"
        )

        val termsField = CheckboxField(
            id = "terms",
            label = "Accept Terms"
        )

        // 🔧 Simulate user input
        emailField.value = "test@gmail.com"
        genderField.value = "Male"
        dobField.value = System.currentTimeMillis()
        termsField.value = true

        formView.addField(emailField)
        formView.addField(genderField)
        formView.addField(dobField)
        formView.addField(termsField)

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            formView.submit(object : FormSubmitListener {

                override fun onSuccess(data: Map<String, Any?>) {
                    Toast.makeText(
                        this@MainActivity,
                        "Form Success: $data",
                        Toast.LENGTH_LONG
                    ).show()
                }

                override fun onError(errors: Map<String, List<String>>) {
                    Toast.makeText(
                        this@MainActivity,
                        "Errors: $errors",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
        }
    }
}
package com.ext.android_formfields

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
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
        val container = findViewById<LinearLayout>(R.id.formContainer)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val formView = FormView(this, container)

        formView.addField(
            TextField(
                "email",
                "Email",
                validators = listOf(RequiredValidator())
            )
        )

        formView.addField(
            DropdownField(
                "gender",
                "Gender",
                listOf("Male", "Female", "Other")
            )
        )

        formView.addField(DateField("dob", "Date of Birth"))
        formView.addField(CheckboxField("terms", "Accept Terms"))

        btnSubmit.setOnClickListener {
            formView.submit(object : FormSubmitListener {
                override fun onSuccess(data: Map<String, Any?>) {
                    Toast.makeText(this@MainActivity, "$data", Toast.LENGTH_LONG).show()
                }

                override fun onError(errors: Map<String, List<String>>) {
                    Toast.makeText(this@MainActivity, "$errors", Toast.LENGTH_LONG).show()
                }
            })
        }
    }
}
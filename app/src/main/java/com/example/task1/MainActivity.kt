package com.example.task1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextName: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var buttonSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        editTextName = findViewById(R.id.editTextName)
        editTextEmail = findViewById(R.id.editTextEmail)
        buttonSave = findViewById(R.id.buttonSave)
    }

    private fun setupClickListeners() {
        buttonSave.setOnClickListener {
            val name = editTextName.text.toString().trim()
            val email = editTextEmail.text.toString().trim()

            if (validateInput(name, email)) {
                navigateToProfile(name, email)
            }
        }
    }

    private fun validateInput(name: String, email: String): Boolean {
        return when {
            name.isEmpty() -> {
                editTextName.error = "Введите имя"
                false
            }
            email.isEmpty() -> {
                editTextEmail.error = "Введите email"
                false
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                editTextEmail.error = "Неверный формат email"
                false
            }
            else -> true
        }
    }

    private fun navigateToProfile(name: String, email: String) {
        val intent = Intent(this, ProfileActivity::class.java).apply {
            putExtra("USER_NAME", name)
            putExtra("USER_EMAIL", email)
        }
        startActivity(intent)
    }
}

package com.example.task1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var textViewName: TextView
    private lateinit var textViewEmail: TextView
    private lateinit var buttonBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        initViews()
        displayUserData()
        setupClickListeners()
    }

    private fun initViews() {
        textViewName = findViewById(R.id.textViewName)
        textViewEmail = findViewById(R.id.textViewEmail)
        buttonBack = findViewById(R.id.buttonBack)
    }

    private fun displayUserData() {
        val userName = intent.getStringExtra("USER_NAME") ?: ""
        val userEmail = intent.getStringExtra("USER_EMAIL") ?: ""

        textViewName.text = "Имя: $userName"
        textViewEmail.text = "Email: $userEmail"
    }

    private fun setupClickListeners() {
        buttonBack.setOnClickListener {
            finish()
        }
    }
}

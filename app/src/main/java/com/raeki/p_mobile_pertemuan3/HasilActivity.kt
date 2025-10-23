package com.raeki.p_mobile_pertemuan3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HasilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        val tvResult = findViewById<TextView>(R.id.tvResult)

        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val age = intent.getStringExtra("age")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")

        val resultText = """
            Full Name: $fullName
            Username: $username
            Age: $age
            Email: $email
            Gender: $gender
        """.trimIndent()

        tvResult.text = resultText
    }
}
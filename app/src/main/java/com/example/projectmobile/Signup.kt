package com.example.projectmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Signup : AppCompatActivity() {
    var edtSpass: EditText? = null
    var edtSemail: EditText? = null
    var edtSuser: EditText? = null
    var edtSconf: EditText? = null
    var btn_Ssignup: Button? = null
    var txt_Slogin: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init()

        btn_Ssignup?.setOnClickListener {
            if (validateRegistration()) {
                // Success case
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, Termcondition::class.java)
                startActivity(intent)
                finish()
            }
        }

        txt_Slogin?.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }
    }

    private fun init() {
        edtSpass = findViewById(R.id.edtSpass)
        edtSemail = findViewById(R.id.edtSemail)
        edtSuser = findViewById(R.id.edtSuser)
        edtSconf = findViewById(R.id.edtSconf)
        btn_Ssignup = findViewById(R.id.btn_Ssignup)
        txt_Slogin = findViewById(R.id.text_Slogin)
    }

    private fun validateRegistration(): Boolean {
        val user = edtSuser?.text.toString().trim()
        val email = edtSemail?.text.toString().trim()
        val pass = edtSpass?.text.toString()
        val conf = edtSconf?.text.toString()

        // 1. Username Validation (English or Thai)
        val userPattern = "^[a-zA-Zก-๙\\s]+$".toRegex()
        if (user.isEmpty()) {
            edtSuser?.error = "Username is required"
            return false
        } else if (!user.matches(userPattern)) {
            edtSuser?.error = "Username must be English or Thai characters only"
            return false
        }

        // 2. Email Validation (@gmail.com or @kkumail.com)
        if (email.isEmpty()) {
            edtSemail?.error = "Email is required"
            return false
        } else if (!(email.endsWith("@gmail.com") || email.endsWith("@kkumail.com"))) {
            edtSemail?.error = "Email must be @gmail.com or @kkumail.com"
            return false
        }

        // 3. Password Validation (Letter + Number + Special Char + Length >= 8)
        val passPattern = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&])[A-Za-z\\d@$!%*#?&]{8,}$".toRegex()
        if (!pass.matches(passPattern)) {
            edtSpass?.error = "Password must be at least 8 characters with letters, numbers, and special characters"
            return false
        }
        // 4. Confirm Password Validation
        if (conf != pass) {
            edtSconf?.error = "Passwords do not match"
            return false
        }

        return true // All conditions met
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
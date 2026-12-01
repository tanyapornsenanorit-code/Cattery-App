package com.example.projectmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    var edt_Luser: EditText? = null
    var edt_Lpass: EditText? = null
    var btn_Lsignup: Button? = null
    var btn_Lsignin: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        init()

        // เมื่อกด Sign In
        btn_Lsignin?.setOnClickListener {
            if (validateLogin()) {
                // 1. ดึงชื่อที่กรอกไว้
                val username = edt_Luser?.text.toString().trim()

                // 2. แสดงข้อความ Welcome (ภาษาอังกฤษตามที่คุณต้องการ)
                Toast.makeText(this, "Welcome, $username!", Toast.LENGTH_SHORT).show()

                // 3. ไปหน้า Home
                val intent = Intent(this, Home::class.java)
                intent.putExtra("USER_NAME", username)
                startActivity(intent)
                finish()
            }
        }

        btn_Lsignup?.setOnClickListener {
            val intent = Intent(this, Signup::class.java)
            startActivity(intent)
        }
    }

    private fun init() {
        edt_Luser = findViewById(R.id.edt_Luser)
        edt_Lpass = findViewById(R.id.edt_Lpass)
        btn_Lsignin = findViewById(R.id.btn_Lsignin)
        btn_Lsignup = findViewById(R.id.btn_Lsignup)
    }

    private fun validateLogin(): Boolean {
        val user = edt_Luser?.text.toString().trim()
        val pass = edt_Lpass?.text.toString()

        // Username Validation
        val userPattern = "^[a-zA-Z\\s]+$".toRegex()
        if (user.isEmpty()) {
            edt_Luser?.error = "Please enter your username"
            return false
        } else if (!user.matches(userPattern)) {
            edt_Luser?.error = "Username must contain only English characters"
            return false
        }

        // Password Validation
        val passPattern = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&])[A-Za-z\\d@$!%*#?&]{8,}$".toRegex()
        if (pass.isEmpty()) {
            edt_Lpass?.error = "Please enter your password"
            return false
        } else if (!pass.matches(passPattern)) {
            edt_Lpass?.error = "Password must be 8+ characters with letters, numbers, and symbols"
            return false
        }

        return true
    }
}
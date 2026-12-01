package com.example.projectmobile

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class Home : AppCompatActivity() {
    var txt_Hscott: TextView? = null
    var txt_Hbritish: TextView? = null
    var txt_Hragdll: TextView? = null
    var txt_Hper: TextView? = null
    var txt_Hmun: TextView? = null
    var txt_Hi: TextView? = null
    var txt_Hrecently: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        // จัดการระยะขอบหน้าจอ (System Bars)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. เชื่อม ID ตัวแปร
        init()

        // 2. รับข้อมูล Username จาก Intent (ที่ส่งมาจากหน้า Login)
        val username = intent.getStringExtra("USER_NAME")
        if (!username.isNullOrEmpty()) {
            txt_Hi?.text = "Hi, $username"
        } else {
            txt_Hi?.text = "Hi, Guest" // กรณีเปิดแอปมาโดยไม่ได้ผ่านหน้า Login
        }

        // 3. ตั้งค่าการคลิกเลือกสายพันธุ์แมวเพื่อไปหน้า SearchResult
        val categories = listOf(txt_Hscott, txt_Hbritish, txt_Hragdll, txt_Hper, txt_Hmun)
        categories.forEach { textView ->
            textView?.setOnClickListener {
                val intent = Intent(this, SearchResult::class.java)
                startActivity(intent)
            }
        }
        txt_Hrecently?.setOnClickListener {
            val intent = Intent(this, Detail::class.java)
            startActivity(intent)
        }

        // 4. จัดการ Bottom Navigation
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_Home

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_Home -> true // อยู่หน้านี้อยู่แล้ว
                R.id.nav_search -> {
                    startActivity(Intent(this, Search::class.java))
                    true
                }
                R.id.nav_sell -> {
                    startActivity(Intent(this, Sell::class.java))
                    true
                }
                R.id.nav_noti -> {
                    startActivity(Intent(this, Notification::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, Profile::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun init() {
        txt_Hscott = findViewById(R.id.txt_Hscott)
        txt_Hmun = findViewById(R.id.txt_Hmun)
        txt_Hper = findViewById(R.id.txt_Hper)
        txt_Hragdll = findViewById(R.id.txt_Hragdll)
        txt_Hbritish = findViewById(R.id.txt_Hbritish)
        txt_Hi = findViewById(R.id.txt_Hi)
        txt_Hrecently= findViewById(R.id.txt_Hrecently)
    }
}
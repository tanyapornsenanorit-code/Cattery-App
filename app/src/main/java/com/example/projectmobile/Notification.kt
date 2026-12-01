package com.example.projectmobile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class Notification : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notification)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- 🔙 โค้ดสำหรับปุ่ม Back มุมซ้ายบน ---
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        // --- 💬 โค้ดสำหรับกดกล่องแชทแล้วเด้งไปหน้า ChatActivity ---
        val chatItem1 = findViewById<View>(R.id.chatItem1)
        val chatItem2 = findViewById<View>(R.id.chatItem2)
        val chatItem3 = findViewById<View>(R.id.chatItem3)
        val chatItem4 = findViewById<View>(R.id.chatItem4)

        // สร้างฟังก์ชันสั้นๆ ให้เปิดหน้าแชท
        val openChat = View.OnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }

        // ผูกปุ่มเข้ากับฟังก์ชัน
        chatItem1.setOnClickListener(openChat)
        chatItem2.setOnClickListener(openChat)
        chatItem3.setOnClickListener(openChat)
        chatItem4.setOnClickListener(openChat)


        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_noti // ไฮไลท์ที่เมนู Notification

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_Home -> {
                    startActivity(Intent(this, Home::class.java))
                    true
                }
                R.id.nav_search -> {
                    startActivity(Intent(this, Search::class.java))
                    true
                }
                R.id.nav_sell -> {
                    startActivity(Intent(this, Sell::class.java))
                    true
                }
                R.id.nav_noti -> true
                R.id.nav_profile -> {
                    startActivity(Intent(this, Profile::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
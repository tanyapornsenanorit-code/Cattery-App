package com.example.projectmobile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class Profile : AppCompatActivity() {
    // ประกาศตัวแปร Global
    private var txt_Pid: TextView? = null
    private var img_Peditid: ImageView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // ---------------------------------------------------------
        // 🌟 ส่วนที่เพิ่มเข้ามา: รับข้อมูลแมวจากหน้า Detail มาแสดงในการ์ด
        // ---------------------------------------------------------
        // 1. รับข้อมูลที่ถูกแนบมา
        val orderBreed = intent.getStringExtra("ORDER_BREED") ?: "British Shorthair" // ถ้าไม่มีข้อมูลให้โชว์ค่าเริ่มต้น
        val orderAge = intent.getStringExtra("ORDER_AGE") ?: "1 year"
        val orderPrice = intent.getStringExtra("ORDER_PRICE") ?: "3,500"
        val orderImage = intent.getIntExtra("ORDER_IMAGE", 0)

        // 2. เชื่อมต่อกับ UI ของการ์ด My Orders
        val orderImgCat = findViewById<ImageView>(R.id.orderImgCat)
        val orderTxtBreed = findViewById<TextView>(R.id.orderTxtBreed)
        val orderTxtAge = findViewById<TextView>(R.id.orderTxtAge)
        val orderTxtPrice = findViewById<TextView>(R.id.orderTxtPrice)

        // 3. เอาข้อมูลไปใส่ในการ์ด
        orderTxtBreed.text = orderBreed
        orderTxtAge.text = orderAge

        // เช็คว่าราคาที่ส่งมามี $ อยู่แล้วไหม ถ้าไม่มีก็เติมให้
        if (orderPrice.contains("$")) {
            orderTxtPrice.text = "Total : $orderPrice"
        } else {
            orderTxtPrice.text = "Total : $$orderPrice"
        }

        if (orderImage != 0) {
            orderImgCat.setImageResource(orderImage)
        }

        // ทำให้ปุ่มลูกศรย้อนกลับมุมซ้ายบนทำงาน
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
        // ---------------------------------------------------------

        // --- 1. จัดการ Bottom Navigation ---
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_profile // แก้ให้ไฮไลท์ที่เมนู Profile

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
                R.id.nav_noti -> {
                    startActivity(Intent(this, Notification::class.java))
                    true
                }
                R.id.nav_profile -> true // อยู่หน้านี้อยู่แล้ว ไม่ต้องโหลดซ้ำ
                else -> false
            }
        }

        // --- 2. ฟังก์ชันแก้ไขชื่อโปรไฟล์ (txt_Pid) ---
        txt_Pid = findViewById(R.id.txt_Pid)
        img_Peditid = findViewById(R.id.img_Peditid)

        img_Peditid?.setOnClickListener {
            // สร้างช่องกรอกข้อความ (EditText)
            val input = EditText(this)
            input.setText(txt_Pid?.text.toString()) // เอาข้อความเดิมมาใส่รอไว้

            // แสดงหน้าต่าง Pop-up (AlertDialog)
            AlertDialog.Builder(this)
                .setTitle("แก้ไขชื่อของคุณ")
                .setMessage("กรุณาระบุชื่อใหม่ที่ต้องการแสดง")
                .setView(input) // ใส่ช่องกรอกลงในหน้าต่าง
                .setPositiveButton("บันทึก") { _, _ ->
                    val newName = input.text.toString()
                    if (newName.isNotBlank()) {
                        txt_Pid?.text = newName
                    }
                }
                .setNegativeButton("ยกเลิก", null)
                .show()
        }

        // --- 3. จัดการระบบ Tabs (Orders, Tracking, Reviews) ---
        val tabOrders = findViewById<TextView>(R.id.tabOrders)
        val tabTracking = findViewById<TextView>(R.id.tabTracking)
        val tabReviews = findViewById<TextView>(R.id.tabReviews)

        val layoutOrders = findViewById<LinearLayout>(R.id.layoutOrders)
        val layoutTracking = findViewById<LinearLayout>(R.id.layoutTracking)
        val layoutReviews = findViewById<LinearLayout>(R.id.layoutReviews)

        fun resetTabs() {
            val colorUnselected = android.graphics.Color.parseColor("#C1A382")
            val tabs = listOf(tabOrders, tabTracking, tabReviews)
            tabs.forEach {
                it.setBackgroundResource(android.R.color.transparent)
                it.setTextColor(colorUnselected)
            }
        }

        tabOrders.setOnClickListener {
            resetTabs()
            tabOrders.setBackgroundResource(R.drawable.tabselected)
            tabOrders.setTextColor(android.graphics.Color.WHITE)
            layoutOrders.visibility = View.VISIBLE
            layoutTracking.visibility = View.GONE
            layoutReviews.visibility = View.GONE
        }

        tabTracking.setOnClickListener {
            resetTabs()
            tabTracking.setBackgroundResource(R.drawable.tabselected)
            tabTracking.setTextColor(android.graphics.Color.WHITE)
            layoutOrders.visibility = View.GONE
            layoutTracking.visibility = View.VISIBLE
            layoutReviews.visibility = View.GONE
        }

        tabReviews.setOnClickListener {
            resetTabs()
            tabReviews.setBackgroundResource(R.drawable.tabselected)
            tabReviews.setTextColor(android.graphics.Color.WHITE)
            layoutOrders.visibility = View.GONE
            layoutTracking.visibility = View.GONE
            layoutReviews.visibility = View.VISIBLE
        }

        // --- 4. จัดการระบบ Pop-up การสั่งซื้อ ---
        val popupOverlay = findViewById<FrameLayout>(R.id.popupOverlay)
        val popupConfirm = findViewById<CardView>(R.id.popupConfirm)
        val popupSuccess = findViewById<CardView>(R.id.popupSuccess)
        val btnCheckOut = findViewById<CardView>(R.id.btnCheckOut)
        val btnConfirmYes = findViewById<TextView>(R.id.btnConfirmYes)
        val btnConfirmNo = findViewById<TextView>(R.id.btnConfirmNo)
        val btnCloseSuccess = findViewById<TextView>(R.id.btnCloseSuccess)

        btnCheckOut.setOnClickListener {
            popupOverlay.visibility = View.VISIBLE
            popupConfirm.visibility = View.VISIBLE
            popupSuccess.visibility = View.GONE
        }

        btnConfirmNo.setOnClickListener {
            popupOverlay.visibility = View.GONE
        }

        btnConfirmYes.setOnClickListener {
            popupConfirm.visibility = View.GONE
            popupSuccess.visibility = View.VISIBLE
        }

        btnCloseSuccess.setOnClickListener {
            popupOverlay.visibility = View.GONE
            tabTracking.performClick() // กลับไปหน้า Tracking
        }

        // เริ่มต้นด้วยหน้า Orders
        tabOrders.performClick()
    }
}
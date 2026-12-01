package com.example.projectmobile

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Detail : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. รับข้อมูลที่ส่งมาจากการ์ด
        val breed = intent.getStringExtra("CAT_BREED") ?: "Unknown"
        val age = intent.getStringExtra("CAT_AGE") ?: "Unknown"
        val imageResId = intent.getIntExtra("CAT_IMAGE", 0)
        val price = intent.getStringExtra("CAT_PRICE") ?: "-"
        val location = intent.getStringExtra("CAT_LOCATION") ?: "-"
        val weight = intent.getStringExtra("CAT_WEIGHT") ?: "-"
        val pedigree = intent.getStringExtra("CAT_PEDIGREE") ?: "-"
        val description = intent.getStringExtra("CAT_DESC") ?: "-"

        // 2. เชื่อมต่อกับ UI
        val detailImageView = findViewById<ImageView>(R.id.imgCatLarge)
        val detailBreedTextView = findViewById<TextView>(R.id.txtCatName)
        val detailPriceTextView = findViewById<TextView>(R.id.txtPrice)
        val detailDescTextView = findViewById<TextView>(R.id.txtDescription)

        // (ID พวกนี้คือสิ่งที่คุณต้องตั้งเพิ่มในสเตปที่ 1 นะครับ)
        val detailLocationTextView = findViewById<TextView>(R.id.txtLocation)
        val detailWeightTextView = findViewById<TextView>(R.id.txtWeight)
        val detailAgeTextView = findViewById<TextView>(R.id.txtAgeDetail)
        val detailPedigreeTextView = findViewById<TextView>(R.id.txtPedigree)

        val backButton = findViewById<ImageView>(R.id.imageView16) // ปุ่มลูกศรย้อนกลับ

        val btnCheckOut = findViewById<android.widget.Button>(R.id.btnCheckOut)


        btnCheckOut.setOnClickListener {
            // สมมติว่าไฟล์หน้าโปรไฟล์ของคุณชื่อ Profile
            val intent = android.content.Intent(this, Profile::class.java)

            // ⚠️ ส่งข้อมูลของแมวที่แสดงอยู่ตอนนี้ ต่อไปให้หน้า Profile
            intent.putExtra("ORDER_BREED", breed)
            intent.putExtra("ORDER_AGE", age)
            intent.putExtra("ORDER_PRICE", price)
            intent.putExtra("ORDER_IMAGE", imageResId)

            startActivity(intent)
        }

        // 3. เอาข้อมูลไปใส่ในหน้าจอ
        detailBreedTextView.text = breed
        detailAgeTextView.text = age
        detailPriceTextView.text = price
        detailLocationTextView.text = location
        detailWeightTextView.text = weight
        detailPedigreeTextView.text = pedigree
        detailDescTextView.text = description

        if (imageResId != 0) {
            detailImageView.setImageResource(imageResId)
        }

        // 4. สั่งให้ปุ่มย้อนกลับทำงาน
        backButton.setOnClickListener {
            finish() // ปิดหน้านี้ เพื่อกลับไปหน้าก่อนหน้า
        }
    }
}
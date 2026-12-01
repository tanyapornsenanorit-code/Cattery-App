package com.example.projectmobile

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchResult : AppCompatActivity() {

    // จำลองฐานข้อมูลแมวทั้งหมด (ของจริงคุณอาจจะดึงรูปจาก drawable ของคุณเอง)
    private val allCats = listOf(
        CatModel(
            1,
            "British Shorthair",
            "1 Year",
            R.drawable.cat_british,
            "$2,000",
            "Bangkok, Thailand",
            "4 Kg",
            "WCF",
            "น้องบริติชหน้ากลม นิสัยขี้อ้อน กินเก่งมาก สุขภาพแข็งแรง เหมาะสำหรับเลี้ยงในระบบปิดครับ"
        ),
        CatModel(
            2,
            "Persian",
            "2 Years",
            R.drawable.cat_persian,
            "$1,500",
            "Chiang Mai, Thailand",
            "4.5 Kg",
            "CFA",
            "น้องเปอร์เซียขนฟูฟ่อง นิสัยเรียบร้อย ไม่ค่อยร้องกวน ชอบมานอนซบและให้แปรงขนมากครับ"
        ),
        CatModel(
            3,
            "Scottish Fold",
            "6 Months",
            R.drawable.cat_scottish,
            "$2,500",
            "Phuket, Thailand",
            "2.5 Kg",
            "WCF",
            "สก็อตทิชโฟลด์หูพับตาโต วัยกำลังซน ขี้เล่น ร่าเริง เข้ากับเด็กและสัตว์เลี้ยงตัวอื่นได้ดีเยี่ยม"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search_result)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. รับคำค้นหาที่ส่งมาจากหน้า Search.kt
        val searchQuery = intent.getStringExtra("CAT_BREED_QUERY") ?: ""

        // 2. กรองข้อมูล (ถ้าพิมพ์ "British" ก็จะเจอ British Shorthair ทั้งหมด)
        val filteredCats = if (searchQuery.isNotEmpty()) {
            allCats.filter { cat ->
                cat.breed.contains(searchQuery, ignoreCase = true)
            }
        } else {
            // ถ้าไม่ได้พิมพ์อะไรมาเลย จะโชว์ทั้งหมดก็ได้ หรือจะให้เป็น list เปล่าๆ ก็ได้ (ในที่นี้ให้โชว์ทั้งหมด)
            allCats
        }

        // 3. ตั้งค่า RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewSearchResult)

        // ใช้ GridLayoutManager แบ่งเป็น 2 คอลัมน์
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // เอาข้อมูลที่กรองแล้ว (filteredCats) ส่งให้ Adapter
        val adapter = CatAdapter(filteredCats)
        recyclerView.adapter = adapter

        val backButton = findViewById<ImageView>(R.id.btnBack)
        backButton.setOnClickListener {
            finish()
        }
    }
}
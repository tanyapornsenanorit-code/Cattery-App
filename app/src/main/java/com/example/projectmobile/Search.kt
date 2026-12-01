package com.example.projectmobile

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.ImageView // สมมติว่าปุ่มแว่นขยายเป็น ImageView หรือ Button
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class Search : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- 1. จัดการ Bottom Navigation ---
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_search

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_Home -> {
                    startActivity(Intent(this, Home::class.java))
                    true
                }
                R.id.nav_search -> true // อยู่หน้านี้อยู่แล้ว ไม่ต้อง start ซ้ำ (แก้จากเดิม)
                R.id.nav_sell -> {
                    startActivity(Intent(this, Sell::class.java))
                    true
                }
                R.id.nav_noti -> {
                    startActivity(Intent(this, Notification::class.java))
                    true
                }
                R.id.nav_profile -> { // สมมติว่ามีหน้า Profile
                    // startActivity(Intent(this, Profile::class.java))
                    true
                }
                else -> false
            }
        }

        // --- 2. จัดการ Chip (ตัวกรอง) ---
        fun setupChipClick(chip: TextView) {
            chip.setOnClickListener {
                chip.isSelected = !chip.isSelected
                if (chip.isSelected) {
                    chip.setBackgroundResource(R.drawable.chipselect)
                    chip.setTextColor(Color.WHITE)
                } else {
                    chip.setBackgroundResource(R.drawable.unselectchip)
                    chip.setTextColor(Color.parseColor("#C1A382"))
                }
            }
        }

        setupChipClick(findViewById(R.id.chipWCF))
        setupChipClick(findViewById(R.id.chipCFA))
        setupChipClick(findViewById(R.id.chipARC))
        setupChipClick(findViewById(R.id.chipSCFC))
        setupChipClick(findViewById(R.id.chipTICA))

        // --- 3. จัดการ SeekBar (ดึงออกมาไว้ข้างนอกฟังก์ชัน Chip) ---
        val seekBar = findViewById<SeekBar>(R.id.seekBar)
        val ageText = findViewById<TextView>(R.id.textView19)
        seekBar.max = 84

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(p0: SeekBar?, progress: Int, p2: Boolean) {
                val years = progress / 12
                val months = progress % 12
                if (years > 0) {
                    ageText.text = "1 month - $years Years"
                } else {
                    val displayMonth = if (months == 0) 1 else months
                    ageText.text = "1 month - $displayMonth Months"
                }
            }
            override fun onStartTrackingTouch(p0: SeekBar?) {}
            override fun onStopTrackingTouch(p0: SeekBar?) {}
        })

        // --- 4. สำคัญที่สุด! โค้ดสำหรับกดค้นหา แล้วเด้งไปหน้า SearchResult ---
        // สมมติว่า R.id.searchEditText คือช่องกรอกข้อความ และ R.id.btnSearch คือปุ่มแว่นขยาย
        val searchEditText = findViewById<EditText>(R.id.editTextText2)

// ตรวจจับการกดปุ่ม "Enter" หรือ "Search" บนแป้นพิมพ์คีย์บอร์ดมือถือ
        searchEditText.setOnEditorActionListener { _, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                actionId == EditorInfo.IME_ACTION_DONE ||
                (event != null && event.keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_DOWN)) {

                val query = searchEditText.text.toString().trim()

                // เช็คว่าไม่ได้พิมพ์ช่องว่างเปล่าๆ ค่อยส่งไปหน้าถัดไป
                if (query.isNotEmpty()) {
                    val intent = Intent(this, SearchResult::class.java)
                    intent.putExtra("CAT_BREED_QUERY", query)

                    // (ออปชันเสริม) ถ้าคุณอยากส่งค่า Filter อื่นๆ เช่น อายุ หรือ ใบรับรอง ไปด้วย ก็เพิ่ม putExtra ตรงนี้ได้เลยครับ

                    startActivity(intent)
                }
                true // คืนค่า true เพื่อบอกว่าเรารับรู้คำสั่งนี้แล้ว
            } else {
                false
            }
        }
    }
}
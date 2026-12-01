package com.example.projectmobile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.io.File
import java.io.FileOutputStream

class Sell : AppCompatActivity() {
    private var edt_Sellname: EditText? = null
    private var edt_Selldes: EditText? = null
    private var edt_selldate: EditText? = null
    private var edt_SellM: EditText? = null
    private var edt_SellY: EditText? = null
    private var btnAddCat: Button? = null
    private var txt_Selllocation: EditText? = null
    private var Cv_img1: CardView? = null
    private var Cv_img2: CardView? = null
    private var img_show1: ImageView? = null
    private var img_show2: ImageView? = null

    private var currentImageTarget: Int = 0

    // ส่วนจัดการการเลือกรูปภาพพร้อมระบบแจ้งเตือน Error เป็นรูปภาพ
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            try {
                val inputStream = contentResolver.openInputStream(uri) ?: throw Exception("Cannot open stream")
                val fileName = "temp_img_${System.currentTimeMillis()}.jpg"
                val tempFile = File(cacheDir, fileName)
                val outputStream = FileOutputStream(tempFile)

                inputStream.use { input ->
                    outputStream.use { output ->
                        input.copyTo(output)
                    }
                }

                val finalUri = Uri.fromFile(tempFile)
                if (currentImageTarget == R.id.Cv_img1) {
                    img_show1?.setImageURI(finalUri)
                    img_show1?.scaleType = ImageView.ScaleType.CENTER_CROP
                } else if (currentImageTarget == R.id.Cv_img2) {
                    img_show2?.setImageURI(finalUri)
                    img_show2?.scaleType = ImageView.ScaleType.CENTER_CROP
                }
            } catch (e: Exception) {
                e.printStackTrace()
                showUploadError("เกิดข้อผิดพลาดในการอัปโหลด")
            }
        } else {
            Toast.makeText(this, "ไม่ได้เลือกรูปภาพ", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sell)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        init()

        Cv_img1?.setOnClickListener {
            currentImageTarget = R.id.Cv_img1
            pickImageLauncher.launch("image/*")
        }

        Cv_img2?.setOnClickListener {
            currentImageTarget = R.id.Cv_img2
            pickImageLauncher.launch("image/*")
        }

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        setupBottomNavigation()
        setupGenderButtons()
        setupSpinnerAndCheckbox()

        btnAddCat?.setOnClickListener {
            if (validateSellData()) {
                Toast.makeText(this, "เพิ่มข้อมูลสำเร็จ!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun init() {
        edt_Sellname = findViewById(R.id.edt_Sellname)
        edt_Selldes = findViewById(R.id.edt_Selldes)
        edt_selldate = findViewById(R.id.edt_selldate)
        edt_SellM = findViewById(R.id.edt_SellM)
        edt_SellY = findViewById(R.id.edt_SellY)
        btnAddCat = findViewById(R.id.btnAddCat)
        txt_Selllocation = findViewById(R.id.txt_Selllocation)
        Cv_img1 = findViewById(R.id.Cv_img1)
        Cv_img2 = findViewById(R.id.Cv_img2)
        img_show1 = findViewById(R.id.img_show1)
        img_show2 = findViewById(R.id.img_show2)
    }

    private fun showUploadError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        if (currentImageTarget == R.id.Cv_img1) {
            img_show1?.setImageResource(R.drawable.imgerror)
            img_show1?.scaleType = ImageView.ScaleType.CENTER_INSIDE
        } else {
            img_show2?.setImageResource(R.drawable.imgerror)
            img_show2?.scaleType = ImageView.ScaleType.CENTER_INSIDE
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_sell
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_Home -> { startActivity(Intent(this, Home::class.java)); true }
                R.id.nav_search -> { startActivity(Intent(this, Search::class.java)); true }
                R.id.nav_sell -> true
                R.id.nav_noti -> { startActivity(Intent(this, Notification::class.java)); true }
                R.id.nav_profile -> { startActivity(Intent(this, Profile::class.java)); true }
                else -> false
            }
        }
    }

    private fun setupGenderButtons() {
        val btnMale = findViewById<TextView>(R.id.btnMale)
        val btnFemale = findViewById<TextView>(R.id.btnFemale)
        btnMale.setOnClickListener {
            btnMale.setBackgroundResource(R.drawable.genderselected)
            btnMale.setTextColor(android.graphics.Color.WHITE)
            btnMale.text = "✓ Male"
            btnFemale.setBackgroundResource(R.drawable.unselectgender)
            btnFemale.setTextColor(android.graphics.Color.parseColor("#B8966F"))
            btnFemale.text = "Female"
        }
        btnFemale.setOnClickListener {
            btnFemale.setBackgroundResource(R.drawable.genderselected)
            btnFemale.setTextColor(android.graphics.Color.WHITE)
            btnFemale.text = "✓ Female"
            btnMale.setBackgroundResource(R.drawable.unselectgender)
            btnMale.setTextColor(android.graphics.Color.parseColor("#B8966F"))
            btnMale.text = "Male"
        }
    }

    private fun setupSpinnerAndCheckbox() {
        val spinnerStatus = findViewById<Spinner>(R.id.spinnerStatus)
        val statusOptions = arrayOf("Available", "Pending", "Sold Out")

        val adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, statusOptions) {
            override fun getView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val v = super.getView(position, convertView, parent)
                (v as TextView).setTextColor(android.graphics.Color.parseColor("#B8966F"))
                v.textSize = 16f
                return v
            }

            override fun getDropDownView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val v = super.getDropDownView(position, convertView, parent)
                (v as TextView).setTextColor(android.graphics.Color.parseColor("#B8966F"))
                v.setBackgroundColor(android.graphics.Color.WHITE)
                return v
            }
        } // ปิดปีกกาของ object

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStatus.adapter = adapter
    } // ปิดปีกกาของ setupSpinnerAndCheckbox

    private fun validateSellData(): Boolean {
        val name = edt_Sellname?.text.toString().trim()
        val day = edt_selldate?.text.toString().trim()
        val location = txt_Selllocation?.text.toString().trim()

        if (name.isEmpty()) { edt_Sellname?.error = "Required"; return false }
        if (day.isEmpty()) { edt_selldate?.error = "Required"; return false }
        if (location.isEmpty()) { txt_Selllocation?.error = "Required"; return false }
        return true
    }
}
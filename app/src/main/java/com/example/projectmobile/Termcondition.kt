package com.example.projectmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Termcondition : AppCompatActivity() {
    var btnTgs: Button?=null
    var checkBox: CheckBox?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_termcondition)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init()
        btnTgs?.isEnabled = false

        // 2. ดักจับเหตุการณ์เมื่อ CheckBox ถูกคลิก (ติ๊กเข้า หรือ ติ๊กออก)
        checkBox?.setOnCheckedChangeListener { _, isChecked ->
            // ถ้า isChecked เป็น true (ติ๊กแล้ว) ปุ่มจะ Enable
            // ถ้า isChecked เป็น false (ยังไม่ติ๊ก) ปุ่มจะ Disable
            btnTgs?.isEnabled = isChecked
        }

        // 3. เมื่อปุ่มถูกกด (จะกดได้ก็ต่อเมื่อติ๊ก CheckBox แล้วเท่านั้น)
        btnTgs?.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)

        }
    }
    private fun init() {
        btnTgs= findViewById(R.id.btnTgs)
        checkBox= findViewById(R.id.checkBox)
    }
}
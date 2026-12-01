package com.example.projectmobile
data class ChatMessage(
    val id: String = "",
    val text: String = "",      // เปลี่ยนจาก message เป็น text ให้ตรงกับ Adapter
    val senderId: String = "",
    val timestamp: Long = 0     // เพิ่มตัวนี้เข้าไปเพื่อให้โชว์เวลาได้
)
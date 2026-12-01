package com.example.projectmobile

// เพิ่มข้อมูล ราคา, สถานที่, น้ำหนัก, ใบเพ็ด, คำอธิบาย เข้ามา
data class CatModel(
    val id: Int,
    val breed: String,
    val age: String,
    val imageResId: Int,
    val price: String,
    val location: String,
    val weight: String,
    val pedigree: String,
    val description: String
)
package com.example.androidfragmenthw

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // ใส่เฉพาะ "รหัสเต็ม" ตามที่มีจริงในโปรเจกต์
    private val studentIds = listOf(
        "66102122105",
        "66102122106",
        "66102122108",
        "66102122109",
        "66102122110",
        "66102122111",
        "66102122112",
        "66102122120",
        "66102122124", // << ของคุณ
        "66102122128",
        "66102122135"
    )

    private val basePackage = "com.example.androidfragmenthw" // แก้ให้ตรงแพ็กเกจจริง

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lv = findViewById<ListView>(R.id.listView)

        // โชว์เป็น "A<รหัส>Activity"
        val labels = studentIds.map { "A${it}Activity" }

        lv.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            labels
        )

        lv.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->
                val sid = studentIds[position]
                val className = "$basePackage.A${sid}Activity"
                try {
                    val clazz = Class.forName(className)
                    val intent = Intent(this, clazz)
                    startActivity(intent)
                } catch (e: ClassNotFoundException) {
                    Toast.makeText(this, "ไม่พบคลาส: $className", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this, "เปิดไม่ได้: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}

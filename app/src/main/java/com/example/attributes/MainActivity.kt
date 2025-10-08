package com.example.attributes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edit = findViewById<EditText>(R.id.edit_text)

        findViewById<Button>(R.id.btn_bg_red).setOnClickListener {
            edit.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
        }
        findViewById<Button>(R.id.btn_bg_green).setOnClickListener {
            edit.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_green_light))
        }
        findViewById<Button>(R.id.btn_txt_white).setOnClickListener {
            edit.setTextColor(ContextCompat.getColor(this, android.R.color.white))
        }
        findViewById<Button>(R.id.btn_txt_black).setOnClickListener {
            edit.setTextColor(ContextCompat.getColor(this, android.R.color.black))
        }
        findViewById<Button>(R.id.btn_size_14).setOnClickListener {
            edit.textSize = 14f
        }
        findViewById<Button>(R.id.btn_size_24).setOnClickListener {
            edit.textSize = 24f
        }
    }
}

package com.example.nammahomestay

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class PropertyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_property)

        val bookBtn = findViewById<Button>(R.id.bookBtn)

        bookBtn.setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }
    }
}
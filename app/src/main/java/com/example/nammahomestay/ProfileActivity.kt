package com.example.nammahomestay

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val propertyBtn = findViewById<Button>(R.id.propertyBtn)

        propertyBtn.setOnClickListener {
            startActivity(Intent(this, PropertyActivity::class.java))
        }
    }
}
package com.example.xhaw_app3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Testimonials : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_testimonials)

        // Top nav buttons
        val homeBtn: Button = findViewById(R.id.btnHome)
        val sixWeekBtn: Button = findViewById(R.id.btn6Week)
        val sixMonthBtn: Button = findViewById(R.id.btn6Month)

        homeBtn.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        sixWeekBtn.setOnClickListener {
            val intent = Intent(this, Six_Week_Courses::class.java)
            startActivity(intent)
        }

        sixMonthBtn.setOnClickListener {
            val intent = Intent(this, Six_Month::class.java)
            startActivity(intent)
        }


        // Second row buttons
        val priceBtn: Button = findViewById(R.id.btnPrice)
        val testimonialBtn: Button = findViewById(R.id.btnTestimonail)
        val contactBtn: Button = findViewById(R.id.btnContact)

        priceBtn.setOnClickListener {
            val intent = Intent(this, Total_Fees::class.java)
            startActivity(intent)
        }

        testimonialBtn.setOnClickListener {
            val intent = Intent(this, Testimonials::class.java)
            startActivity(intent)
        }

        contactBtn.setOnClickListener {
            val intent = Intent(this, Contact::class.java)
            startActivity(intent)
        }

        // 2 Last buttons
        val home2Btn: Button = findViewById(R.id.btnHome2)
        val feesBtn: Button = findViewById(R.id.btnFees)

        home2Btn.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        feesBtn.setOnClickListener {
            val intent = Intent(this, Total_Fees::class.java)
            startActivity(intent)
        }
    }
}


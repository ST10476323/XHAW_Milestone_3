package com.example.xhaw_app3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Life_Skills : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_life_skills)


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

        // Back to home button
        val backhomebtn: Button = findViewById(R.id.btnBackHome)

        backhomebtn.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }


            // Action buttons (enroll, brochure, admissions, visit)
            val enrollBtn: Button = findViewById(R.id.btnEnroll)
            val brochureBtn: Button = findViewById(R.id.btnDownload)
            val contactAdmissionsBtn: Button = findViewById(R.id.btnAdmissions)
            val scheduleVisitBtn: Button = findViewById(R.id.btnVisit)

            enrollBtn.setOnClickListener {
                val intent = Intent(this, Total_Fees::class.java)
                startActivity(intent)
            }

            brochureBtn.setOnClickListener {
                Toast.makeText(this, "Download Brochure clicked", Toast.LENGTH_SHORT).show()
            }

            contactAdmissionsBtn.setOnClickListener {
                val intent = Intent(this, Contact::class.java)
                startActivity(intent)
            }

            scheduleVisitBtn.setOnClickListener {
                Toast.makeText(this, "Schedule Visit clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }

package com.example.xhaw_app3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Total_Fees : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_total_fees)


        // Helper function for showing Toasts
        fun Button.showToast(message: String) {
            setOnClickListener {
                Toast.makeText(this@Total_Fees, message, Toast.LENGTH_SHORT).show()
            }
        }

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


        // Handle safe zones
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        // fees sum box
        val checkboxFirstAid: CheckBox = findViewById(R.id.checkboxFirstAid)
        val checkboxSewing: CheckBox = findViewById(R.id.checkboxSewing)
        val checkboxLandscaping: CheckBox = findViewById(R.id.checkboxLandscaping)
        val checkboxLifeSkills: CheckBox = findViewById(R.id.checkboxLifeSkills)
        val checkboxChildMinding: CheckBox = findViewById(R.id.checkboxChild)
        val checkboxCooking: CheckBox = findViewById(R.id.checkboxCooking)
        val checkboxGarden: CheckBox = findViewById(R.id.checkboxGarden)

        val totalFeesDisplay: TextView = findViewById(R.id.totalFeesDisplay)

        // Course prices
        val coursePrices = mapOf(
            checkboxFirstAid to 1500,
            checkboxSewing to 1500,
            checkboxLandscaping to 1500,
            checkboxLifeSkills to 1500,
            checkboxChildMinding to 750,
            checkboxCooking to 750,
            checkboxGarden to 750
        )

        // Function to update total with the discounts
        fun updateTotal() {
            var total = 0
            var selectedTotalCourses = 0

            for ((checkbox, price) in coursePrices) {
                if (checkbox.isChecked) {
                    total += price
                    selectedTotalCourses++
                }
            }

            // Apply discounts
            val discount = when {
                selectedTotalCourses >= 3 -> 0.15   // 15% discount
                selectedTotalCourses == 2 -> 0.05   // 5% discount
                else -> 0.0
            }

            val finalTotal = (total - (total * discount)).toInt()

            if (discount > 0) {
                val discountPercent = (discount * 100).toInt()
                totalFeesDisplay.text =
                    "Total: R$total\nDiscount: $discountPercent%\nFinal Total: R$finalTotal"
            } else {
                totalFeesDisplay.text = "Total: R$total"
            }
        }

        // Add listeners to checkboxes
        for (checkbox in coursePrices.keys) {
            checkbox.setOnCheckedChangeListener { _, _ -> updateTotal() }
        }

        // Call once at start (so it doesn’t stay blank)
        updateTotal()
    }
}



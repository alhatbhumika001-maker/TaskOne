package com.example.unitconverterapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var inputValue: EditText
    lateinit var conversionType: Spinner
    lateinit var convertBtn: Button
    lateinit var resultText: TextView

    val conversions = arrayOf(
        "Centimeter to Meter",
        "Meter to Centimeter",
        "Gram to Kilogram",
        "Kilogram to Gram"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputValue = findViewById(R.id.inputValue)
        conversionType = findViewById(R.id.conversionType)
        convertBtn = findViewById(R.id.convertBtn)
        resultText = findViewById(R.id.resultText)

        val adapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_dropdown_item, conversions)

        conversionType.adapter = adapter

        convertBtn.setOnClickListener {

            val value = inputValue.text.toString().toDouble()
            val type = conversionType.selectedItemPosition
            var result = 0.0

            when(type){

                0 -> result = value / 100
                1 -> result = value * 100
                2 -> result = value / 1000
                3 -> result = value * 1000
            }

            resultText.text = "Result: $result"
        }
    }
}
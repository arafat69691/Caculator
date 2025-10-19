package com.example.cacluatornew

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cacluatornew.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnCalculate.setOnClickListener {
            calculateResult()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun calculateResult(){
        val numOneText = binding.etNumberOne.text.toString()
        val numTwoText = binding.etNumberTwo.text.toString()

        if (numOneText.isEmpty() || numTwoText.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }
        val num1 = numOneText.toDoubleOrNull()
        val num2 = numTwoText.toDoubleOrNull()

        if (num1 == null || num2 == null) {
            Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show()
            return
        }
        val sum = num1 + num2
        val subtract = num1 - num2
        val product = num1 * num2
        val quotient = if (num2 != 0.0) num1 / num2 else "Infinity"
        val modulus = if (num2 != 0.0) num1 % num2 else "N0"


        binding.tvResult.text = "Addition: $sum\n" +
                "Subtraction: $subtract\n" +
                "Multiplication: $product\n" +
                "Division: $quotient\n" +
                "Modulus: $modulus"

    }
}
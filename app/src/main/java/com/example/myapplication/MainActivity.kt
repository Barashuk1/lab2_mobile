package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var coalInput: EditText
    private lateinit var mazutInput: EditText
    private lateinit var gasInput: EditText
    private lateinit var clearButton: Button
    private lateinit var calculateButton: Button
    private lateinit var resultsContainer: LinearLayout
    private lateinit var resultsText: TextView
    private lateinit var calculator: EmissionCalculator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        calculator = EmissionCalculator()
        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        coalInput = findViewById(R.id.coalInput)
        mazutInput = findViewById(R.id.mazutInput)
        gasInput = findViewById(R.id.gasInput)
        clearButton = findViewById(R.id.clearButton)
        calculateButton = findViewById(R.id.calculateButton)
        resultsContainer = findViewById(R.id.resultsContainer)
        resultsText = findViewById(R.id.resultsText)
    }

    private fun setupClickListeners() {
        clearButton.setOnClickListener {
            clearInputs()
        }

        calculateButton.setOnClickListener {
            calculateEmissions()
        }
    }

    private fun clearInputs() {
        coalInput.setText("")
        mazutInput.setText("")
        gasInput.setText("")
        resultsContainer.visibility = View.GONE
    }

    private fun calculateEmissions() {
        val coalData = coalInput.text.toString().toDoubleOrNull() ?: 0.0
        val mazutData = mazutInput.text.toString().toDoubleOrNull() ?: 0.0
        val gasData = gasInput.text.toString().toDoubleOrNull() ?: 0.0

        val results = calculator.calculateEmissions(coalData, mazutData, gasData)
        displayResults(results)
    }

    private fun displayResults(results: EmissionCalculator.EmissionResults) {
        val resultsString = calculator.formatResults(results)
        resultsText.text = resultsString
        resultsContainer.visibility = View.VISIBLE
    }
}
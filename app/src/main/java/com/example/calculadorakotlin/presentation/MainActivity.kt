package com.example.calculadorakotlin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var display: TextView
    private var current = ""
    private var previous = ""
    private var operator = ""
    private var operatorPressed = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

        setupNumberButtons()
        setupOperatorButtons()
        setupSpecialButtons()
    }

    private fun setupNumberButtons() {
        val numbers = listOf(
            R.id.btn0 to "0", R.id.btn1 to "1", R.id.btn2 to "2",
            R.id.btn3 to "3", R.id.btn4 to "4", R.id.btn5 to "5",
            R.id.btn6 to "6", R.id.btn7 to "7", R.id.btn8 to "8",
            R.id.btn9 to "9"
        )

        for ((id, value) in numbers) {
            findViewById<Button>(id).setOnClickListener {
                if (operatorPressed) {
                    current = value
                    operatorPressed = false
                } else {
                    current += value
                }
                updateDisplay()
            }
        }
    }

    private fun setupOperatorButtons() {
        findViewById<Button>(R.id.btnAdd).setOnClickListener { handleOperator("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { handleOperator("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { handleOperator("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { handleOperator("/") }
        findViewById<Button>(R.id.btnEq).setOnClickListener { calculateResult() }
    }

    private fun setupSpecialButtons() {
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            current = ""
            previous = ""
            operator = ""
            operatorPressed = false
            updateDisplay()
        }
    }

    private fun handleOperator(op: String) {
        if (current.isEmpty()) return
        if (previous.isNotEmpty() && !operatorPressed) {
            calculateResult()
        }
        previous = current
        operator = op
        operatorPressed = true
    }

    private fun calculateResult() {
        if (current.isEmpty() || previous.isEmpty()) return

        val num1 = previous.toDoubleOrNull()
        val num2 = current.toDoubleOrNull()
        val result = when (operator) {
            "+" -> num1?.plus(num2 ?: 0.0)
            "-" -> num1?.minus(num2 ?: 0.0)
            "*" -> num1?.times(num2 ?: 0.0)
            "/" -> if (num2 == 0.0) null else num1?.div(num2 ?: 1.0)
            else -> null
        }

        current = result?.let {
            if (it == it.toLong().toDouble()) it.toLong().toString() else it.toString()
        } ?: "Err"

        previous = ""
        operator = ""
        operatorPressed = true
        updateDisplay()
    }

    private fun updateDisplay() {
        display.text = if (current.isEmpty()) "0" else current
    }
}

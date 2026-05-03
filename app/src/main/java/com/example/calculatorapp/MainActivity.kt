package com.example.calculatorapp

import android.R.id.input
import android.icu.text.DecimalFormat
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    // Kotlin Static Class Approach
    companion object{
        private const val ADDITION = '+'
        private const val SUBTRACTION = '-'
        private const val MULTIPLICATION = '*'
        private const val DIVISION = '/'
        private const val PERCENT = '%'
    }

    private  var currentSymbol : Char? = null

    private var firstValue : Double = Double.NaN
    private var secondValue : Double = Double.NaN

    private lateinit var inputDisplay : TextView
    private lateinit var outputDisplay : TextView

    private lateinit var button0 : MaterialButton
    private lateinit var button1 : MaterialButton
    private lateinit var button2 : MaterialButton
    private lateinit var button3 : MaterialButton
    private lateinit var button4 : MaterialButton
    private lateinit var button5 : MaterialButton
    private lateinit var button6 : MaterialButton
    private lateinit var button7 : MaterialButton
    private lateinit var button8 : MaterialButton
    private lateinit var button9 : MaterialButton
    private lateinit var buttonDot : MaterialButton
    private lateinit var buttonAdd : MaterialButton
    private lateinit var buttonSubtract: MaterialButton
    private lateinit var buttonMultiply : MaterialButton
    private lateinit var buttonDivide : MaterialButton
    private lateinit var buttonPercent : MaterialButton
    private lateinit var buttonClear : MaterialButton
    private lateinit var button0FF : MaterialButton
    private lateinit var buttonEqual : MaterialButton

    private lateinit var decimalFormat: DecimalFormat



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        decimalFormat = DecimalFormat("#.#######")

        inputDisplay = findViewById<TextView>(R.id.input)
        outputDisplay = findViewById<TextView>(R.id.output)

        button0 = findViewById<MaterialButton>(R.id.btn0)
        button1 = findViewById<MaterialButton>(R.id.btn1)
        button2 = findViewById<MaterialButton>(R.id.btn2)
        button3 = findViewById<MaterialButton>(R.id.btn3)
        button4 = findViewById<MaterialButton>(R.id.btn4)
        button5 = findViewById<MaterialButton>(R.id.btn5)
        button6 = findViewById<MaterialButton>(R.id.btn6)
        button7 = findViewById<MaterialButton>(R.id.btn7)
        button8 = findViewById<MaterialButton>(R.id.btn8)
        button9 = findViewById<MaterialButton>(R.id.btn9)

        buttonAdd = findViewById<MaterialButton>(R.id.add)
        buttonSubtract = findViewById<MaterialButton>(R.id.subtract)
        buttonDivide = findViewById<MaterialButton>(R.id.division)
        buttonMultiply = findViewById<MaterialButton>(R.id.multiply)
        buttonDot = findViewById<MaterialButton>(R.id.btnPoint)
        buttonClear = findViewById<MaterialButton>(R.id.clear)
        button0FF = findViewById<MaterialButton>(R.id.off)
        buttonEqual = findViewById<MaterialButton>(R.id.equal)
        buttonPercent = findViewById<MaterialButton>(R.id.percent)

        button0.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "0"
        }

        button1.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "1"
        }

        button2.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "2"
        }

        button3.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "3"
        }

        button4.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "4"
        }

        button5.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "5"
        }

        button6.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "6"
        }

        button7.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "7"
        }

        button8.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "8"
        }

        button9.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "9"
        }

        buttonAdd.setOnClickListener {
            allCalculations()
            currentSymbol = ADDITION
            outputDisplay.text = decimalFormat.format(firstValue) + "+"
            inputDisplay.text = null
        }

        buttonSubtract.setOnClickListener {
            allCalculations()
            currentSymbol = SUBTRACTION
            outputDisplay.text = decimalFormat.format(firstValue) + "-"
            inputDisplay.text = null
        }

        buttonMultiply.setOnClickListener {
            allCalculations()
            currentSymbol = MULTIPLICATION
            outputDisplay.text = decimalFormat.format(firstValue) + "x"
            inputDisplay.text = null
        }

        buttonDivide.setOnClickListener {
            allCalculations()
            currentSymbol = DIVISION
            outputDisplay.text = decimalFormat.format(firstValue) + "/"
            inputDisplay.text = null
        }

        buttonPercent.setOnClickListener {
            allCalculations()
            currentSymbol = PERCENT
            outputDisplay.text = decimalFormat.format(firstValue) + "%"
            inputDisplay.text = null
        }

        buttonDot.setOnClickListener {
            inputDisplay.text = inputDisplay.text.toString() + "."
        }

        buttonClear.setOnClickListener {
            if(inputDisplay.text.length > 0){
                var currentText : CharSequence = inputDisplay.text
                inputDisplay.text = currentText.subSequence(0, currentText.length - 1)
            }
            else{
                firstValue = Double.NaN
                secondValue = Double.NaN
                inputDisplay.text = ""
                outputDisplay.text = ""
            }
        }

        button0FF.setOnClickListener {
            finish()
        }

        buttonEqual.setOnClickListener{
            allCalculations()
            outputDisplay.text = decimalFormat.format(firstValue)
            firstValue = Double.NaN
            currentSymbol = '0'
        }



    }

    private fun allCalculations(){

        val input = inputDisplay.text.toString()

        if(input.isBlank()) return

        if(!firstValue.isNaN()){
            secondValue = inputDisplay.text.toString().toDouble()
            inputDisplay.text = ""

            if(currentSymbol == ADDITION)
                firstValue += secondValue
            else if(currentSymbol == SUBTRACTION)
                firstValue -= secondValue
            else if(currentSymbol == MULTIPLICATION)
                firstValue *= secondValue
            else if(currentSymbol == DIVISION)
                firstValue /= secondValue
            else if(currentSymbol == PERCENT)
                firstValue %= secondValue
        }
        else{
            firstValue = input.toDoubleOrNull() ?: Double.NaN
        }
    }
}
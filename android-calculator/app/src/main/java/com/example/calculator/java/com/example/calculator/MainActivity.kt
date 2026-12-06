package com.example.calculator

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.WindowInsets
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var expressionText: TextView
    private lateinit var resultText: TextView
    private var expression = ""

    private val backgroundColor = Color.rgb(10, 17, 30)
    private val displayColor = Color.rgb(20, 30, 48)
    private val numberColor = Color.rgb(31, 45, 68)
    private val utilityColor = Color.rgb(45, 61, 86)
    private val operatorColor = Color.rgb(39, 105, 111)
    private val accentColor = Color.rgb(104, 224, 187)
    private val textColor = Color.rgb(245, 248, 252)
    private val mutedColor = Color.rgb(151, 166, 188)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(true)
        }

        setContentView(createScreen())
    }

    // Builds the complete calculator screen.
    private fun createScreen(): LinearLayout {
        val screen = LinearLayout(this)
        screen.orientation = LinearLayout.VERTICAL
        screen.setBackgroundColor(backgroundColor)
        screen.setPadding(dp(12), dp(22), dp(12), dp(16))

        screen.setOnApplyWindowInsetsListener { view, insets ->
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val systemBars = insets.getInsets(WindowInsets.Type.systemBars())
                view.setPadding(
                    dp(12),
                    dp(22) + systemBars.top,
                    dp(12),
                    dp(16) + systemBars.bottom
                )
            }
            insets
        }

        addHeader(screen)
        addDisplay(screen)
        addKeyboard(screen)
        addFooter(screen)
        screen.requestApplyInsets()
        return screen
    }

    private fun addHeader(parent: LinearLayout) {
        val header = LinearLayout(this)
        header.orientation = LinearLayout.VERTICAL
        header.setPadding(0, 0, 0, dp(18))
        header.addView(createText("CALCULATOR", 12f, accentColor, true))
        header.addView(createText("Simple. Fast. Accurate.", 25f, textColor, true))
        parent.addView(header)
    }

    private fun addDisplay(parent: LinearLayout) {
        val display = LinearLayout(this)
        display.orientation = LinearLayout.VERTICAL
        display.gravity = Gravity.BOTTOM or Gravity.END
        display.setPadding(dp(20), dp(18), dp(20), dp(18))
        display.background = roundedBackground(displayColor, 24)

        expressionText = createText("", 16f, mutedColor, false)
        resultText = createText("0", 45f, textColor, true)
        expressionText.gravity = Gravity.END or Gravity.CENTER_VERTICAL
        resultText.gravity = Gravity.END or Gravity.CENTER_VERTICAL

        display.addView(expressionText, LinearLayout.LayoutParams(-1, dp(30)))
        display.addView(resultText, LinearLayout.LayoutParams(-1, dp(64)))
        parent.addView(display, LinearLayout.LayoutParams(-1, dp(138)))
    }

    private fun addKeyboard(parent: LinearLayout) {
        val keyboard = LinearLayout(this)
        keyboard.orientation = LinearLayout.VERTICAL
        keyboard.setPadding(0, dp(52), 0, 0)

        val rows = listOf(
            listOf("AC", "DEL", "%", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "−"),
            listOf("1", "2", "3", "+"),
            listOf("0", ".", "=")
        )

        for (rowValues in rows) {
            val row = LinearLayout(this)
            row.orientation = LinearLayout.HORIZONTAL

            for (value in rowValues) {
                val weight = if (value == "0") 2f else 1f
                val button = createButton(value)
                val params = LinearLayout.LayoutParams(0, -1, weight)
                params.setMargins(dp(4), dp(4), dp(4), dp(4))
                row.addView(button, params)
            }
            keyboard.addView(row, LinearLayout.LayoutParams(-1, 0, 1f))
        }

        parent.addView(keyboard, LinearLayout.LayoutParams(-1, 0, 1f))
    }

    private fun addFooter(parent: LinearLayout) {
        val footer = createText("Tap a key to begin", 12f, mutedColor, false)
        footer.gravity = Gravity.CENTER
        parent.addView(footer, LinearLayout.LayoutParams(-1, dp(26)))
    }

    private fun createText(value: String, size: Float, color: Int, bold: Boolean): TextView {
        val text = TextView(this)
        text.text = value
        text.textSize = size
        text.setTextColor(color)
        text.gravity = Gravity.CENTER_VERTICAL
        if (bold) text.setTypeface(null, Typeface.BOLD)
        return text
    }

    private fun createButton(value: String): Button {
        val button = Button(this)
        button.text = value
        button.textSize = if (value == "=") 22f else 18f
        button.isAllCaps = false
        button.stateListAnimator = null
        button.setTextColor(if (value == "=") Color.rgb(7, 35, 29) else textColor)
        button.background = roundedBackground(buttonColor(value), 18)
        button.setOnClickListener { handleInput(value) }
        return button
    }

    private fun buttonColor(value: String): Int {
        return when {
            value == "=" -> accentColor
            value in listOf("+", "−", "×", "÷") -> operatorColor
            value in listOf("AC", "DEL", "%") -> utilityColor
            else -> numberColor
        }
    }

    private fun handleInput(value: String) {
        when (value) {
            "AC" -> expression = ""
            "DEL" -> expression = expression.dropLast(1)
            "=" -> calculate()
            "+", "×", "÷" -> addOperator(value)
            "−" -> addMinus()
            else -> expression += value
        }
        updateDisplay()
    }

    private fun addOperator(operator: String) {
        if (expression.isNotEmpty() && expression.last() !in "+−×÷") {
            expression += operator
        }
    }

    private fun addMinus() {
        if (expression.isEmpty() || expression.last() in "+−×÷") {
            expression += "−"
        } else {
            addOperator("−")
        }
    }

    private fun calculate() {
        try {
            val answer = CalculatorEngine.evaluate(expression)
            expression = CalculatorEngine.format(answer)
        } catch (_: Exception) {
            expression = "Error"
        }
    }

    private fun updateDisplay() {
        expressionText.text = expression
        resultText.text = if (expression.isEmpty()) "0" else expression
    }

    private fun roundedBackground(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}

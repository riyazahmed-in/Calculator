package com.example.calculator

import java.util.Locale

/** Contains calculator logic separately from the Android user interface. */
object CalculatorEngine {

    // Public method used by MainActivity to calculate an expression.
    fun evaluate(input: String): Double {
        val parser = Parser(input)
        val answer = parser.parseExpression()
        parser.ensureFinished()
        if (!answer.isFinite()) throw ArithmeticException("Invalid result")
        return answer
    }

    fun format(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            String.format(Locale.US, "%.10f", value).trimEnd('0').trimEnd('.')
        }
    }

    // The parser follows normal mathematical precedence: * and / before + and -.
    private class Parser(input: String) {
        private val text = input
            .replace("×", "*")
            .replace("÷", "/")
            .replace("−", "-")
        private var index = 0

        fun parseExpression(): Double {
            var value = parseTerm()
            while (index < text.length) {
                value = when (text[index]) {
                    '+' -> { index++; value + parseTerm() }
                    '-' -> { index++; value - parseTerm() }
                    else -> return value
                }
            }
            return value
        }

        private fun parseTerm(): Double {
            var value = parseFactor()
            while (index < text.length) {
                value = when (text[index]) {
                    '*' -> { index++; value * parseFactor() }
                    '/' -> { index++; value / parseFactor() }
                    else -> return value
                }
            }
            return value
        }

        private fun parseFactor(): Double {
            if (index < text.length && text[index] == '+') {
                index++
                return parseFactor()
            }
            if (index < text.length && text[index] == '-') {
                index++
                return -parseFactor()
            }

            var value = parseNumber()
            while (index < text.length && text[index] == '%') {
                value /= 100
                index++
            }
            return value
        }

        private fun parseNumber(): Double {
            val start = index
            while (index < text.length && (text[index].isDigit() || text[index] == '.')) {
                index++
            }
            if (start == index) throw IllegalArgumentException("Number expected")
            return text.substring(start, index).toDouble()
        }

        fun ensureFinished() {
            if (index != text.length) throw IllegalArgumentException("Invalid expression")
        }
    }
}

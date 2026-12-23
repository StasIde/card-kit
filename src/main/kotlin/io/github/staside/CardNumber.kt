package io.github.staside.cardkit

public enum class CardBrand { VISA, MASTERCARD, AMEX, UNKNOWN }

public object CardNumber {
    private val LENGTH = 13..19

    /** Checks length and the Luhn checksum. Spaces and dashes are ignored. */
    public fun isValid(input: String): Boolean {
        val digits = normalize(input) ?: return false
        if (digits.length !in LENGTH) return false

        val sum = digits.reversed().mapIndexed { index, char ->
            val digit = char.digitToInt()
            if (index % 2 == 0) digit else (digit * 2).let { if (it > 9) it - 9 else it }
        }.sum()
        return sum % 10 == 0
    }

    /** Detects the brand by the leading digits. */
    public fun brand(input: String): CardBrand {
        val digits = normalize(input) ?: return CardBrand.UNKNOWN
        val two = digits.take(2).toInt()
        val four = digits.take(4).toInt()
        return when {
            digits.startsWith("4") -> CardBrand.VISA
            two in 51..55 || four in 2221..2720 -> CardBrand.MASTERCARD
            two == 34 || two == 37 -> CardBrand.AMEX
            else -> CardBrand.UNKNOWN
        }
    }

    /** Keeps the first 6 and last 4 digits. Returns null if the length is wrong. */
    public fun mask(input: String): String? {
        val digits = normalize(input)?.takeIf { it.length in LENGTH } ?: return null
        val masked = digits.take(6) + "*".repeat(digits.length - 10) + digits.takeLast(4)
        return masked.chunked(4).joinToString(" ")
    }

    private fun normalize(input: String): String? =
        input.filterNot { it == ' ' || it == '-' }
            .takeIf { it.isNotEmpty() && it.all { char -> char in '0'..'9' } }
}
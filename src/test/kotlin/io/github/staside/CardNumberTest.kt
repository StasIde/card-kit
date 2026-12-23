package io.github.staside.cardkit

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CardNumberTest {
    @Test
    fun validatesLuhn() {
        assertTrue(CardNumber.isValid("4111 1111 1111 1111"))
        assertFalse(CardNumber.isValid("4111 1111 1111 1112"))
        assertFalse(CardNumber.isValid("abc"))
    }

    @Test
    fun detectsBrand() {
        assertEquals(CardBrand.VISA, CardNumber.brand("4111111111111111"))
        assertEquals(CardBrand.MASTERCARD, CardNumber.brand("5555555555554444"))
        assertEquals(CardBrand.AMEX, CardNumber.brand("378282246310005"))
        assertEquals(CardBrand.UNKNOWN, CardNumber.brand(""))
    }

    @Test
    fun masksNumber() {
        assertEquals("4111 11** **** 1111", CardNumber.mask("4111111111111111"))
        assertNull(CardNumber.mask("1234"))
    }
}
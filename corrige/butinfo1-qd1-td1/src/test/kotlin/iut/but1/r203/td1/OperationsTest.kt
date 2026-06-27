package iut.but1.r203.td1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OperationsTest {
    private val operations = Operations()

    @Test
    fun testAdditionner1() {
        assertEquals(10, operations.additionner(arrayOf(5, 5)))
    }

    @Test
    fun testAdditionner2() {
        assertEquals(15, operations.additionner(arrayOf(5, 5, 5)))
    }

    @Test
    fun testAdditionner3() {
        assertEquals(6, operations.additionner(arrayOf(1, 2, 3)))
    }

    @Test
    fun testAdditionner4() {
        assertEquals(6, operations.additionner(arrayOf(2, 1, 3)))
    }

    @Test
    fun testAdditionner5() {
        assertEquals(6, operations.additionner(arrayOf(3, 2, 1)))
    }

    @Test
    fun testAdditionner6() {
        assertEquals(0, operations.additionner(arrayOf(0)))
    }

    @Test
    fun testAdditionner7() {
        assertEquals(0, operations.additionner(arrayOf(-4, 4)))
    }

    @Test
    fun testAdditionner8() {
        assertEquals(0, operations.additionner(arrayOf(-2, 0, 2)))
    }

    @Test
    fun testSoustraire1() {
        assertEquals(0, operations.soustraire(arrayOf(3, 3)))
    }

    @Test
    fun testSoustraire2() {
        assertEquals(-3, operations.soustraire(arrayOf(3, 3, 3)))
    }

    @Test
    fun testSoustraire3() {
        assertEquals(-4, operations.soustraire(arrayOf(1, 2, 3)))
    }

    @Test
    fun testSoustraire4() {
        assertEquals(-2, operations.soustraire(arrayOf(2, 1, 3)))
    }

    @Test
    fun testSoustraire5() {
        assertEquals(0, operations.soustraire(arrayOf(3, 2, 1)))
    }

    @Test
    fun testSoustraire6() {
        assertEquals(0, operations.soustraire(arrayOf(0)))
    }

    @Test
    fun testSoustraire7() {
        assertEquals(-10, operations.soustraire(arrayOf(-5, 5)))
    }

    @Test
    fun testSoustraire8() {
        assertEquals(-4, operations.soustraire(arrayOf(-2, 0, 2)))
    }

    @Test
    fun testMultiplier() {
        assertEquals(6, operations.multiplier(arrayOf(1, 2, 3)))
    }

    @Test
    fun testMultiplierAvecZero() {
        assertEquals(0, operations.multiplier(arrayOf(0, 5, 2)))
    }

    @Test
    fun testMultiplierAvecUnSeulElement() {
        assertEquals(7, operations.multiplier(arrayOf(7)))
    }

    @Test
    fun testSoustraireTableauVideLanceErreur() {
        assertFailsWith<IllegalArgumentException> {
            operations.soustraire(arrayOf())
        }
    }

    @Test
    fun testMultiplierTableauVideLanceErreur() {
        assertFailsWith<IllegalArgumentException> {
            operations.multiplier(arrayOf())
        }
    }
}

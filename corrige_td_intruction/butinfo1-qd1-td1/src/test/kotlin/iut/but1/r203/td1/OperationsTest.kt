package iut.but1.r203.td1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OperationsTest {

    @Test
    fun `additionner doit retourner la somme de plusieurs nombres`() {
        val operations = Operations()
        assertEquals(6, operations.additionner(arrayOf(1, 2, 3)))
    }

    @Test
    fun `soustraire doit soustraire successivement les nombres`() {
        val operations = Operations()
        assertEquals(5, operations.soustraire(arrayOf(10, 3, 2)))
    }

    @Test
    fun `soustraire doit demander au moins deux nombres`() {
        val operations = Operations()
        assertFailsWith<IllegalArgumentException> {
            operations.soustraire(arrayOf(10))
        }
    }

    @Test
    fun `multiplier doit retourner le produit des nombres`() {
        val operations = Operations()
        assertEquals(24, operations.multiplier(arrayOf(2, 3, 4)))
    }

    @Test
    fun `multiplier doit demander au moins un nombre`() {
        val operations = Operations()
        assertFailsWith<IllegalArgumentException> {
            operations.multiplier(arrayOf())
        }
    }
}

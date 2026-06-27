package but1.iut.r203

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OperationsBinairesTest {
    private val operations = OperationsBinaires()

    @Test
    fun testAdditionner() {
        assertEquals(5, operations.additionner(2, 3))
    }

    @Test
    fun testSoustraire() {
        assertEquals(-1, operations.soustraire(2, 3))
    }

    @Test
    fun testMultiplier() {
        assertEquals(6, operations.multiplier(2, 3))
    }

    @Test
    fun testDiviserNaturel() {
        assertEquals(2.5f, operations.diviserNaturel(5, 2), 0.0001f)
    }

    @Test
    fun testDiviserNaturelParZeroLanceArithmeticException() {
        assertFailsWith<ArithmeticException> {
            operations.diviserNaturel(5, 0)
        }
    }

    @Test
    fun testDiviserNaturelAvecNombreNegatifLanceArithmeticException() {
        assertFailsWith<ArithmeticException> {
            operations.diviserNaturel(-5, 3)
        }
    }

    @Test
    fun testFactorielleZero() {
        assertEquals(1, operations.factorielle(0))
    }

    @Test
    fun testFactorielleCinq() {
        assertEquals(120, operations.factorielle(5))
    }

    @Test
    fun testFactorielleNegatifLanceIllegalArgumentException() {
        assertFailsWith<IllegalArgumentException> {
            operations.factorielle(-1)
        }
    }

    @Test
    fun testFactorielleTropGrandLanceArithmeticException() {
        assertFailsWith<ArithmeticException> {
            operations.factorielle(13)
        }
    }
}

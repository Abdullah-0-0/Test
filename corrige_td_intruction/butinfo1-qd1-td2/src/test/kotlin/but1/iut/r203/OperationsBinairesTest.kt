package but1.iut.r203

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OperationsBinairesTest {

    private val operations = OperationsBinaires()

    @Test
    fun `additionner doit retourner la somme de deux entiers`() {
        assertEquals(5, operations.additionner(2, 3))
    }

    @Test
    fun `soustraire doit retourner la difference de deux entiers`() {
        assertEquals(3, operations.soustraire(5, 2))
    }

    @Test
    fun `multiplier doit retourner le produit de deux entiers`() {
        assertEquals(15, operations.multiplier(5, 3))
    }

    @Test
    fun `diviserNaturel doit retourner un quotient flottant`() {
        assertEquals(2.5f, operations.diviserNaturel(5, 2))
    }

    @Test
    fun `diviserNaturel doit lancer une exception pour une division par zero`() {
        assertFailsWith<ArithmeticException> {
            operations.diviserNaturel(5, 0)
        }
    }

    @Test
    fun `diviserNaturel doit lancer une exception pour un nombre negatif`() {
        assertFailsWith<ArithmeticException> {
            operations.diviserNaturel(-5, 2)
        }
    }

    @Test
    fun `factorielle de 0 doit retourner 1`() {
        assertEquals(1, operations.factorielle(0))
    }

    @Test
    fun `factorielle de 5 doit retourner 120`() {
        assertEquals(120, operations.factorielle(5))
    }

    @Test
    fun `factorielle doit lancer une exception pour un nombre negatif`() {
        assertFailsWith<IllegalArgumentException> {
            operations.factorielle(-1)
        }
    }

    @Test
    fun `factorielle doit lancer une exception pour un resultat trop grand`() {
        assertFailsWith<ArithmeticException> {
            operations.factorielle(13)
        }
    }
}

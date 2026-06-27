package but1.iut.r203.calcul

import io.mockk.every
import io.mockk.mockk
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OperationsDependantesTest {

    @Test
    fun `diviserNaturel doit retourner un quotient float`() {
        val operation = OperationsDependantes(mockk(relaxed = true))
        assertEquals(2.5f, operation.diviserNaturel(5, 2))
    }

    @Test
    fun `diviserNaturel doit lever une exception pour division par zero`() {
        val operation = OperationsDependantes(mockk(relaxed = true))
        assertFailsWith<ArithmeticException> {
            operation.diviserNaturel(5, 0)
        }
    }

    @Test
    fun `diviserNaturel doit lever une exception pour nombre negatif`() {
        val operation = OperationsDependantes(mockk(relaxed = true))
        assertFailsWith<ArithmeticException> {
            operation.diviserNaturel(-5, 2)
        }
    }

    @Test
    fun `factorielle doit calculer correctement les valeurs`() {
        val operation = OperationsDependantes(mockk(relaxed = true))
        assertEquals(120, operation.factorielle(5))
        assertEquals(1, operation.factorielle(0))
    }

    @Test
    fun `factorielle doit lever une exception pour parametre negatif`() {
        val operation = OperationsDependantes(mockk(relaxed = true))
        assertFailsWith<IllegalArgumentException> {
            operation.factorielle(-1)
        }
    }

    @Test
    fun `factorielle doit lever une exception pour resultat hors int`() {
        val operation = OperationsDependantes(mockk(relaxed = true))
        assertFailsWith<ArithmeticException> {
            operation.factorielle(13)
        }
    }

    @Test
    fun `diviserNaturelConsole utilise ConsoleReader pour lire les valeurs`() {
        val consoleReader = mockk<ConsoleReader>()
        every { consoleReader.readInt("Dividende : ") } returns 10
        every { consoleReader.readInt("Diviseur : ") } returns 2

        val operation = OperationsDependantes(consoleReader)
        assertEquals(5.0f, operation.diviserNaturelConsole())
    }

    @Test
    fun `factorielleConsole utilise ConsoleReader pour lire le parametre`() {
        val consoleReader = mockk<ConsoleReader>()
        every { consoleReader.readInt("Nombre : ") } returns 6

        val operation = OperationsDependantes(consoleReader)
        assertEquals(720, operation.factorielleConsole())
    }
}

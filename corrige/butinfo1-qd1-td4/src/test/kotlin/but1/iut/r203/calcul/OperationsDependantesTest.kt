package but1.iut.r203.calcul

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OperationsDependantesTest {
    @Test
    fun testDiviserNaturel() {
        val reader = mockk<ConsoleReader>()
        every { reader.readInt(any()) } returnsMany listOf(10, 2)
        val operations = OperationsDependantes(reader)

        assertEquals(5.0f, operations.diviserNaturelConsole())
        verify(exactly = 2) { reader.readInt(any()) }
    }

    @Test
    fun testFactorielleConsole() {
        val reader = mockk<ConsoleReader>()
        every { reader.readInt(any()) } returns 5
        val operations = OperationsDependantes(reader)

        assertEquals(120, operations.factorielleConsole())
        verify(exactly = 1) { reader.readInt(any()) }
    }

    @Test
    fun testFactorielleDirecte() {
        val reader = mockk<ConsoleReader>()
        val operations = OperationsDependantes(reader)

        assertEquals(720, operations.factorielle(6))
    }

    @Test
    fun testFactorielleNegatifLanceIllegalArgumentException() {
        val reader = mockk<ConsoleReader>()
        val operations = OperationsDependantes(reader)

        assertFailsWith<IllegalArgumentException> {
            operations.factorielle(-1)
        }
    }

    @Test
    fun testDiviserNaturelParZeroLanceArithmeticException() {
        val reader = mockk<ConsoleReader>()
        val operations = OperationsDependantes(reader)

        assertFailsWith<ArithmeticException> {
            operations.diviserNaturel(5, 0)
        }
    }
}

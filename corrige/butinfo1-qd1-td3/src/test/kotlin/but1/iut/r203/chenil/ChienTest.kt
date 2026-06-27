package but1.iut.r203.chenil

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals

class ChienTest {
    @Test
    fun testAgeMoisAvecDateProviderFixe() {
        val dateProvider = mockk<DateProvider>()
        every { dateProvider.getDate() } returns LocalDate.of(2022, 1, 1)

        val chien = Chien("Lassie", "Yorkshire", dateProvider)
        chien.setDateNaissance(2021, 2, 28)

        assertEquals(10, chien.ageMois())
    }

    @Test
    fun testAgeMoisAppelleProviderUneFois() {
        val dateProvider = mockk<DateProvider>()
        every { dateProvider.getDate() } returns LocalDate.of(2022, 1, 1)

        val chien = Chien("Médor", "Chihuahua", dateProvider)
        chien.setDateNaissance(2021, 12, 31)

        chien.ageMois()
        verify(exactly = 1) { dateProvider.getDate() }
    }

    @Test
    fun testAgeMoisAvecDateReference() {
        val chien = Chien("Rex", "Berger", SystemDateProvider)
        chien.setDateNaissance(2021, 12, 31)

        assertEquals(1, chien.ageMois(LocalDate.of(2022, 1, 31)))
    }
}

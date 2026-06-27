package but1.iut.r203.chenil

import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ChienTest {

    private class FakeDateProvider(private val date: LocalDate) : DateProvider {
        override fun getDate(): LocalDate = date
    }

    @Test
    fun `ageMois doit calculer l age en mois selon la date fournie par le provider`() {
        val dateDuJour = LocalDate.of(2023, 6, 1)
        val chien = Chien("Lassie", "Yorkshire", FakeDateProvider(dateDuJour))
        chien.setDateNaissance(2022, 6, 1)

        assertEquals(12, chien.ageMois())
    }

    @Test
    fun `ageMoisDate doit calculer l age en mois par rapport a une date de reference`() {
        val dateDuJour = LocalDate.of(2023, 6, 1)
        val chien = Chien("Médor", "Chihuahua", FakeDateProvider(dateDuJour))
        chien.setDateNaissance(2022, 1, 15)

        assertEquals(16, chien.ageMoisDate(LocalDate.of(2023, 5, 15)))
    }

    @Test
    fun `ageMois doit lever une exception si la date de naissance n est pas definie`() {
        val dateDuJour = LocalDate.of(2023, 6, 1)
        val chien = Chien("Lassie", "Yorkshire", FakeDateProvider(dateDuJour))

        assertFailsWith<IllegalStateException> {
            chien.ageMois()
        }
    }
}

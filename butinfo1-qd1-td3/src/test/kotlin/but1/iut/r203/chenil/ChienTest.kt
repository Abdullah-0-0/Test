package but1.iut.r203.chenil
import io.mockk.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.time.DateTimeException
import java.time.LocalDate

class ChienTest {
    var chi = Chien("Rex", "Labrador")
    @Test
    fun getNom() {
        val chi = Chien("Rex", "Labrador")
        assertEquals("Rex", chi.nom)
    }

    @Test
    fun getRace() {
        val chi = Chien("Rex", "Labrador")
        assertEquals("Labrador", chi.race)
    }

    @Test
    fun setDateNaissance() {
        val chi = Chien("Rex", "Labrador")
        chi.setDateNaissance(2020, 1, 1)

        val resultat = chi.toString()
        assertTrue(resultat.contains("2020-01-01"))
    }
    @Test
    fun setDateNaissance1() {
        assertThrows(DateTimeException::class.java){
            val chi = Chien("Rex", "Labrador")
            chi.setDateNaissance(-2020, 13, 11111)

        }

    }
    @Test
    fun setDateNaissance3() {
        assertThrows(DateTimeException::class.java){
            val chi = Chien("Rex", "Labrador")
            chi.setDateNaissance(2100, 2, 29
            )
        }
    }
    @Test
    fun setDateNaissance2() {
        assertThrows(DateTimeException::class.java){
            val chi = Chien("Rex", "Labrador")
            chi.setDateNaissance(2021, 2, 29)

        }

    }

    @Test
    fun ageMois() {
        val chi = Chien("Rex", "Labrador")

        val today = LocalDate.now()
        val past = today.minusYears(2).minusMonths(3)

        chi.setDateNaissance(past.year, past.monthValue, past.dayOfMonth)

        val age = chi.ageMois(LocalDate.now())

        assertEquals(27, age) // 2 ans 3 mois = 27 mois
    }
    @Test
    //CT_age2 : 10 mois entre la naissance le (2021, 2, 28) et le (2022, 1, 1)
    fun CT_age2(){
        val chi = Chien("Rex", "Labrador")
        chi.setDateNaissance(2021, 2, 18)
        val date = DateConsoleSub()
        var dateJour = date.get_Date_Mock(2022,1,1)
        assertEquals(10,chi.ageMois(dateJour))

    }
    @Test
    fun CT_age2_mockk(){
        val chi = Chien("Rex", "Labrador")
        var mockHor = mockk<DateConsoleSub>()
        every { mockHor.getDate() } returns LocalDate.of(2022,1,1)
        var mock_day = mockHor.getDate()
        chi.setDateNaissance(2021, 2, 18)

       assertEquals(10,chi.ageMois(mock_day))

    }
    @Test
    //CT_age3 : 0 mois entre la naissance le (2021, 12, 31) et le (2022, 1, 1)
    fun CT_age3(){
        val chi = Chien("Rex", "Labrador")
        val today = DateConsoleSub()

        chi.setDateNaissance(2021, 12, 31)
        assertEquals(0,chi.ageMois(today.get_Date_Mock(2022,1,1)))
    }
    @Test
    fun CT_age3_mockk(){
        val chi = Chien("Rex", "Labrador")
        var mockHor = mockk<DateConsoleSub>()
        every { mockHor.getDate() } returns LocalDate.of(2022,1,1)
        var mock_day = mockHor.getDate()
        chi.setDateNaissance(2021, 12, 31)

        assertEquals(0,chi.ageMois(mock_day))

    }
    @Test
    //CT_age4 : 1 mois entre la naissance le (2021, 12, 1) et le (2022, 1, 1)
    fun CT_age4(){
        val chi = Chien("Rex", "Labrador")
        val today = DateConsoleSub()
        chi.setDateNaissance(2021,12,1)
        assertEquals(1 , chi.ageMois(today.get_Date_Mock(2022,1,1)))


    }
    @Test
    fun CT_age4_mockk(){
        val chi = Chien("Rex", "Labrador")
        var mockHor = mockk<DateConsoleSub>()
        every { mockHor.getDate() } returns LocalDate.of(2022,1,1)
        var mock_day = mockHor.getDate()
        chi.setDateNaissance(2021,12,1)

        assertEquals(1,chi.ageMois(mock_day))

    }


//    CT_age5 : 12 mois entre la naissance le (2021, 2, 15) et le (2022, 2, 28)
    @Test
    fun CT_age5(){
        val chi = Chien("Rex", "Labrador")
        chi.setDateNaissance(2021,2,15)
        val today = DateConsoleSub()
        assertEquals(12,chi.ageMois(today.get_Date_Mock(2022,2,28)))

    }
    @Test
    fun CT_age5_mockk(){
        val chi = Chien("Rex", "Labrador")
        var mockHor = mockk<DateConsoleSub>()
        every { mockHor.getDate() } returns LocalDate.of(2021,2,15)
        var mock_day = mockHor.getDate()
        chi.setDateNaissance(mock_day.year, mock_day.monthValue, mock_day.dayOfMonth)

        assertEquals(12,chi.ageMois(LocalDate.of(2022,2,28)))

    }
//    CT_age6 : 12 mois entre la naissance le (2021, 2, 15) et le (2022, 2, 15)
    @Test fun CT_age6(){
        val chi = Chien("Rex", "Labrador")
        val today = DateConsoleSub()
        chi.setDateNaissance(2021,2,15)
        assertEquals(12,chi.ageMois(today.get_Date_Mock(2022,2,15)))
    }
    @Test
    fun CT_age6_mockk(){
        val chi = Chien("Rex", "Labrador")
        var mockHor = mockk<DateConsoleSub>()
        every { mockHor.getDate() } returns LocalDate.of(2021,2,15)
        var mock_day = mockHor.getDate()
        chi.setDateNaissance(mock_day.year, mock_day.monthValue, mock_day.dayOfMonth)

        assertEquals(12,chi.ageMois(LocalDate.of(2022,2,15)))

    }
//    CT_age7 : 11 mois entre la naissance le (2021, 2, 15) et le (2022, 2, 1)
    @Test
    fun CT_age7(){
        val chi = Chien("Rex", "Labrador")
        val today = DateConsoleSub()
        chi.setDateNaissance(2021,2,15)
        assertEquals(11,chi.ageMois(today.get_Date_Mock(2022,2,1)))
    }
    @Test
    fun CT_age7_mockk(){
        val chi = Chien("Rex", "Labrador")
        var mockHor = mockk<DateConsoleSub>()
        every { mockHor.getDate() } returns LocalDate.of(2021,2,15)
        var mock_day = mockHor.getDate()
        chi.setDateNaissance(mock_day.year, mock_day.monthValue, mock_day.dayOfMonth)
        assertEquals(11,chi.ageMois(LocalDate.of(2022,2,1)))
        verify(exactly = 1) { mockHor.getDate()}
    }
    @Test
    fun testAgeMois_CT_age7bis(){
        var pre_spy = spyk<DateConsoleSub>()
        every { pre_spy.getDate() } returns LocalDate.of(2022,2,11)
        chi.setDateNaissance(2022, 1, 1)
        var date = pre_spy.getDate()
        assertEquals(1, chi.ageMois(LocalDate.of(date.year, date.monthValue, date.dayOfMonth)),
            "1 mois entre le (2022, 1, 1) et le (2022, 2, 1)")
        verify(exactly = 1) { pre_spy.getDate()}
    }


    @Test
    fun nomInvalide() {
        assertThrows(IllegalArgumentException::class.java) {
            val chi = Chien("ab", "Labrador")
            chi.toString()
        }
    }

    @Test
    fun raceInvalide() {
        assertThrows(IllegalArgumentException::class.java) {
            val chi = Chien("Rex", "aa")
            chi.toString()
        }
    }
}
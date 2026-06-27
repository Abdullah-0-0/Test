package but1.iut.r203.chenil;


import java.time.LocalDate

class DateConsoleSub() : DateProvider{

    override fun getDate(): LocalDate {
        return LocalDate.of(2026,5,5)
    }
    fun get_Date_Mock(annee : Int , mois : Int , jour : Int) : LocalDate{
        return LocalDate.of(annee,mois,jour)
    }
    fun getDate_Spy(){
        TODO()
    }
}
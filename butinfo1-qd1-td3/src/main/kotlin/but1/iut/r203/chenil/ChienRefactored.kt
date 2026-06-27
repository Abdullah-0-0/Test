package but1.iut.r203.chenil

import java.time.LocalDate

class ChienRefactored(nomParam: String, raceParam: String, val dateChoisieProvider:
DateProvider) {

    val nom = nomParam
    var race = raceParam
    var dateNaissance : LocalDate ? = null
        set(value) {field = value}

}



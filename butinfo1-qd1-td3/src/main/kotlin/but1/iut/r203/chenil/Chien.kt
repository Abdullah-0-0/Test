package but1.iut.r203.chenil

import java.time.DateTimeException
import java.time.LocalDate
import java.time.Period

class Chien (nomParam : String, raceParam : String) {
    val nom = nomParam
    val race = raceParam

    private var dateNaissance : LocalDate? = null
        set(value) {
            field = value
        }

    /**
     * Affecte une date de naissance au chien
     * @param anneeNaissance: Int
     * @param moisNaissance: Int
     * @param jourNaissance: Int
     * @throws DateTimeException : quand les paramètres sont incorrects
     */
    fun setDateNaissance(anneeNaissance: Int, moisNaissance: Int, jourNaissance: Int) {
       if ((2000<anneeNaissance && anneeNaissance<=2100) && (0<moisNaissance && moisNaissance<13) &&(0<jourNaissance && jourNaissance<=31)) {
           if ((moisNaissance<7 && moisNaissance == 2 && jourNaissance > 29 && anneeNaissance %4 == 0) && anneeNaissance != 2100 ) {
               throw DateTimeException("jour incoherente $jourNaissance mois de $moisNaissance année bissextile")
           }
           if ((moisNaissance<7 && moisNaissance == 2 && jourNaissance > 28 && anneeNaissance %4 != 0)) {
               throw DateTimeException("jour incoherente $jourNaissance mois de $moisNaissance année non bissextile")
           }
           if ((moisNaissance<7 && moisNaissance %2 == 0 && jourNaissance>30)) throw DateTimeException("mois paire ne se termine jamais au 31")

           dateNaissance = LocalDate.of(anneeNaissance, moisNaissance, jourNaissance)
       }
        else{
            throw DateTimeException("date naissance incoherente")
        }
    }

    /**
     * Calcule l'age en mois du chien
     * @return age : Long
     */
    fun ageMois(dateJour : LocalDate): Long {
//        var dateJour : LocalDate
//        dateJour = LocalDate.now()
        println("Date du jour : " + dateJour)
        var ecart = Period.between(dateNaissance, dateJour)
        return ecart.years * 12L + ecart.months
    }

    /**
     * Calcule l'age en mois du chien par rapport à une date choisie en console
     * @return age : Long
     */
    fun ageMoisDateConsole(): Long{

//
//        print("Année ? ")
//        var anneeConsole = Integer.valueOf(readLine())
//        print("Mois ? ")
//        var moisConsole = Integer.valueOf(readLine())
//        print("Jour ? ")
//        var jourConsole = Integer.valueOf(readLine())
//
//        dateChoisie = LocalDate.of(anneeConsole, moisConsole, jourConsole)
        var dataconsole_sub = DateConsoleSub()
        var date_choix = dataconsole_sub.getDate()
        var ecart = Period.between(dateNaissance,date_choix
        )
        return ecart.years * 12L + ecart.months
    }

    override fun toString(): String {
        if (nom.length<3) throw IllegalArgumentException("nom dois contenir au moins 3 caractéres")
        if (race.length<3) throw IllegalArgumentException("nom dois contenir au moins 3 caractéres")
        return "Chien(nom='$nom', race='$race', dateNaissance=$dateNaissance)"
    }
}
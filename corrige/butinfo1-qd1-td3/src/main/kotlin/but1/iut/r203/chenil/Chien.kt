package but1.iut.r203.chenil

import java.time.LocalDate
import java.time.Period

class Chien(
    nomParam: String,
    raceParam: String,
    private val dateProvider: DateProvider = SystemDateProvider
) {
    val nom = nomParam
    val race = raceParam
    private var dateNaissance: LocalDate? = null

    /**
     * Affecte une date de naissance au chien
     * @param anneeNaissance: Int
     * @param moisNaissance: Int
     * @param jourNaissance: Int
     * @throws DateTimeException : quand les paramètres sont incorrects
     */
    fun setDateNaissance(anneeNaissance: Int, moisNaissance: Int, jourNaissance: Int) {
        dateNaissance = LocalDate.of(anneeNaissance, moisNaissance, jourNaissance)
    }

    /**
     * Calcule l'age en mois du chien en utilisant le fournisseur de date injecté.
     * @return age : Long
     */
    fun ageMois(): Long {
        val dateJour = dateProvider.getDate()
        val ecart = Period.between(dateNaissance, dateJour)
        return ecart.years * 12L + ecart.months
    }

    /**
     * Calcule l'age en mois du chien par rapport à une date donnée.
     * @param dateReference : LocalDate
     * @return age : Long
     */
    fun ageMois(dateReference: LocalDate): Long {
        val ecart = Period.between(dateNaissance, dateReference)
        return ecart.years * 12L + ecart.months
    }

    /**
     * Calcule l'age en mois du chien par rapport à une date choisie en console.
     * Cette méthode n'est pas recommandée pour les tests.
     * @return age : Long
     */
    fun ageMoisDateConsole(): Long {
        print("Année ? ")
        val anneeConsole = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Année invalide")
        print("Mois ? ")
        val moisConsole = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Mois invalide")
        print("Jour ? ")
        val jourConsole = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Jour invalide")

        val dateChoisie = LocalDate.of(anneeConsole, moisConsole, jourConsole)
        val ecart = Period.between(dateNaissance, dateChoisie)
        return ecart.years * 12L + ecart.months
    }

    override fun toString(): String {
        return "Chien(nom='$nom', race='$race', dateNaissance=$dateNaissance)"
    }
}
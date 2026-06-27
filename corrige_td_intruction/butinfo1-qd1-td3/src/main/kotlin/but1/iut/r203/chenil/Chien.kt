package but1.iut.r203.chenil

import java.time.LocalDate
import java.time.Period

class Chien(nomParam: String, raceParam: String, private val dateProvider: DateProvider) {
    val nom = nomParam
    val race = raceParam
    private var dateNaissance: LocalDate? = null

    /**
     * TD3 - Consigne : stocker une date de naissance pour le chien.
     */
    fun setDateNaissance(anneeNaissance: Int, moisNaissance: Int, jourNaissance: Int) {
        dateNaissance = LocalDate.of(anneeNaissance, moisNaissance, jourNaissance)
    }

    /**
     * TD3 - Consigne : calculer l'âge en mois à partir de la date actuelle.
     * Utilise une dépendance DateProvider pour rendre le calcul testable.
     */
    fun ageMois(): Long {
        val naissance = dateNaissance ?: throw IllegalStateException("Date de naissance non définie")
        val dateDuJour = dateProvider.getDate()
        val ecart = Period.between(naissance, dateDuJour)
        return ecart.years * 12L + ecart.months
    }

    /**
     * TD3 - Consigne : calculer l'âge en mois par rapport à une date de référence fournie.
     * Cette méthode sépare la logique métier de la saisie de la date.
     */
    fun ageMoisDate(dateDeReference: LocalDate): Long {
        val naissance = dateNaissance ?: throw IllegalStateException("Date de naissance non définie")
        val ecart = Period.between(naissance, dateDeReference)
        return ecart.years * 12L + ecart.months
    }

    /**
     * TD3 - Interface console pour la saisie d'une date de référence.
     * La lecture se fait ici, la logique de calcul est réutilisée par ageMoisDate().
     */
    fun ageMoisDateConsole(): Long {
        print("Année ? ")
        val anneeConsole = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Année invalide")
        print("Mois ? ")
        val moisConsole = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Mois invalide")
        print("Jour ? ")
        val jourConsole = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Jour invalide")

        val dateChoisie = LocalDate.of(anneeConsole, moisConsole, jourConsole)
        return ageMoisDate(dateChoisie)
    }

    override fun toString(): String {
        return "Chien(nom='$nom', race='$race', dateNaissance=$dateNaissance)"
    }
}
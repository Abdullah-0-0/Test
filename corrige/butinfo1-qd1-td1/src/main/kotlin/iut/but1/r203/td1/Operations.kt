package iut.but1.r203.td1

/**
 * @author mottu-jm (inspired from rpouiller's java code)
 */
class Operations {

    private val COURT = 0
    private val LONG = 1
    private val TRESLONG = 2

    /**
     * Additionner une liste de int
     * @param nombres : int[] tableau d'entiers à additionner
     * @return somme : int
     */
    fun additionner(nombres: Array<Int>): Int {
        val retour = nombres.sum()
        afficherResultat(retour, "addition", COURT)
        return retour
    }

    /**
     * Soustraire successivement des int (requiert au moins 1 nombre)
     * @param nombres : int[] tableau d'entiers à soustraire
     * @return resultat des soustractions
     */
    fun soustraire(nombres: Array<Int>): Int {
        require(nombres.isNotEmpty()) { "Il faut au moins un nombre pour soustraire." }
        val retour = nombres.drop(1).fold(nombres.first()) { acc, nombre -> acc - nombre }
        afficherResultat(retour, "soustraction", TRESLONG)
        return retour
    }

    /**
     * Multiplier une liste de int
     * @param nombres : int[] tableau d'entiers à multiplier
     * @return produit : int
     */
    fun multiplier(nombres: Array<Int>): Int {
        require(nombres.isNotEmpty()) { "Il faut au moins un nombre pour multiplier." }
        val retour = nombres.reduce { acc, nombre -> acc * nombre }
        afficherResultat(retour, "multiplication", LONG)
        return retour
    }

    /**
     * Affiche le resultat de l'operation de differentes manieres (de COURT à TRESLONG pour le parametre de l'afficheur)
     * @param resultat : nombre à afficher
     * @param operation : opération effectuée
     * @param afficheur : constante déterminant la longueur de l'affichage
     */
    private fun afficherResultat(resultat: Int, operation: String, afficheur: Int) {
        when (afficheur) {
            COURT -> println(resultat)
            LONG -> println("Le résultat est $resultat")
            else -> println("Le résultat de la $operation est $resultat")
        }
    }
}
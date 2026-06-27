package but1.iut.r203.calcul

/**
 * @author mottu-jm
 */
class OperationsDependantes(private val consoleReader: ConsoleReader) {

    /**
     * Diviser deux entiers naturels.
     * La logique métier est isolée ici pour pouvoir la tester sans console.
     */
    fun diviserNaturel(dividende: Int, diviseur: Int): Float {
        if (diviseur == 0) {
            throw ArithmeticException("Division par zéro")
        }
        if (dividende < 0 || diviseur < 0) {
            throw ArithmeticException("Division avec un nombre non naturel")
        }
        return dividende.toFloat() / diviseur
    }

    /**
     * Lecture console pour la division naturelle.
     * Cette méthode délègue la saisie à ConsoleReader.
     */
    fun diviserNaturelConsole(): Float {
        val dividende = consoleReader.readInt("Dividende : ")
        val diviseur = consoleReader.readInt("Diviseur : ")
        return diviserNaturel(dividende, diviseur)
    }

    /**
     * Calcul de la factorielle d’un entier positif ou nul.
     * Cette méthode est indépendante de la console et testable directement.
     */
    fun factorielle(n: Int): Int {
        if (n < 0) throw IllegalArgumentException("Paramètre trop petit")
        if (n > 12) throw ArithmeticException("Le résultat dépasse la taille d'un int")
        return (1..n).fold(1) { acc, next -> acc * next }
    }

    /**
     * Lecture console pour la factorielle.
     * La saisie est gérée par ConsoleReader et la logique de calcul est réutilisée.
     */
    fun factorielleConsole(): Int {
        val paramConsole = consoleReader.readInt("Nombre : ")
        return factorielle(paramConsole)
    }
}

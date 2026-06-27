package but1.iut.r203.calcul

/**
 * @author mottu-jm
 */
class OperationsDependantes(private val consoleReader: ConsoleReader) {

    /**
     * Diviser deux entiers
     * @param dividende : entier naturel
     * @param diviseur : entier naturel
     * @return quotient : flottant
     * @throws ArithmeticException : out of Int bounds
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
     * Diviser deux entiers en lisant les valeurs depuis la console.
     */
    fun diviserNaturelConsole(): Float {
        val dividende = consoleReader.readInt("Dividende : ")
        val diviseur = consoleReader.readInt("Diviseur : ")
        return diviserNaturel(dividende, diviseur)
    }

    /**
     * Calcul de la factorielle d’un entier positif ou nul
     * @param n nombre dont on veut calculer la factorielle
     * @return le résultat n! = 1*2*...*n et 0! = 1
     * @throws IllegalArgumentException quand on essaie une factorielle d'un nombre négatif
     * @throws ArithmeticException quand le calcul ne peut pas être fait
     */
    fun factorielle(n: Int): Int {
        if (n < 0) throw IllegalArgumentException("Paramètre trop petit")
        if (n > 12) throw ArithmeticException("Le résultat dépasse la taille d'un int")
        return (1..n).fold(1) { acc, next -> acc * next }
    }

    /**
     * Calcul de la factorielle à partir d'une valeur lue en console.
     */
    fun factorielleConsole(): Int {
        val paramConsole = consoleReader.readInt("Nombre : ")
        return factorielle(paramConsole)
    }
}

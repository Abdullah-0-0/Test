package but1.iut.r203.calcul

class ConsoleReaderImpl : ConsoleReader {
    override fun readInt(prompt: String): Int {
        while (true) {
            print(prompt)
            val value = readLine()?.trim()
            val integer = value?.toIntOrNull()
            if (integer != null) {
                return integer
            }
            println("Entrée invalide, veuillez entrer un entier naturel.")
        }
    }
}

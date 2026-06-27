package but1.iut.r203.calcul

class ConsoleReaderImpl : ConsoleReader {
    override fun readInt(prompt: String): Int {
        print(prompt)
        val line = readLine() ?: throw IllegalArgumentException("Aucune valeur lue")
        return line.toIntOrNull() ?: throw IllegalArgumentException("Valeur non entière : $line")
    }
}

package but1.iut.r203.calcul

fun main() {
    val consoleReader = ConsoleReaderImpl()
    val operations = OperationsDependantes(consoleReader)

    println("Résultat de la division : ${operations.diviserNaturelConsole()}")
    println("Résultat de la factorielle : ${operations.factorielleConsole()}")
}

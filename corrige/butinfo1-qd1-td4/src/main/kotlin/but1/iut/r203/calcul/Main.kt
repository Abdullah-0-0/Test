package but1.iut.r203.calcul

fun main() {
    val consoleReader = ConsoleReaderImpl()
    val operations = OperationsDependantes(consoleReader)

    println("Division naturelle : ${operations.diviserNaturelConsole()}")
    println("Factorielle : ${operations.factorielleConsole()}")
}

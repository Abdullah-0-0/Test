package but1.iut.r203

fun main(args: Array<String>) {
    val op = OperationsBinaires()

    println(op.additionner(1, 2))
    println(op.soustraire(3, 1))
    println(op.multiplier(2, 5))
    println(op.diviserNaturel(10, 2))
    println(op.factorielle(5))
}
package but1.iut.r203.chenil



fun main(args: Array<String>) {
    val dateProvider = SystemDateProvider()

    val ch1 = Chien("Lassie", "Yorkshire", dateProvider)
    ch1.setDateNaissance(2021, 2, 28)
    println(ch1)
    println(ch1.ageMois())

    val ch2 = Chien("Médor", "Chihuahua", dateProvider)
    ch2.setDateNaissance(2021, 2, 15)
    println(ch2.toString())
    println(ch2.ageMoisDateConsole())
}
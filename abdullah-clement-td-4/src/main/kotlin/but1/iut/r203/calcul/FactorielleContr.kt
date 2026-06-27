package but1.iut.r203.calcul

class FactorielleContr(): InterFactorielle {
    var n : Int
    init {
        n = 0
    }

    override fun factorielle(n: Int): Int {
        if (n < 0){
            throw IllegalArgumentException(" n est Negative")
        }
        if (n==0){
            return 1
        }
        if(n>12){
            throw ArithmeticException()
        }
        return n * factorielle(n-1)
    }
}
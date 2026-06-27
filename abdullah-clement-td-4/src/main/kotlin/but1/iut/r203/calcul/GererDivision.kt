package but1.iut.r203.calcul

class GererDivision : NombreDivisProvider{
    private var dividende: Int = 1
    private var diviseur:Int =2

    fun division(dividende : Int,diviseur: Int){
        this.dividende=dividende
        this.diviseur=diviseur
    }

    override fun GetDividende(): Int {
        //return Integer.valueOf(readLine())
        return dividende
    }
    override fun GetDiviseur(): Int{
        //return Integer.valueOf(readLine())
        return diviseur
    }
}
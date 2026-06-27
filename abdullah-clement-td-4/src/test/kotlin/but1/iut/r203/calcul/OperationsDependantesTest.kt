package but1.iut.r203.calcul

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import org.junit.jupiter.params.provider.Arguments.of

class OperationsDependantesTest {
    var fact = FactorielleContr()
    val gererDivi = GererDivision()
    val calcul = OperationsDependantes(gererDivi)


    @Test
    fun diviserNaturelConsole() {
        gererDivi.division(2,2)
        assertEquals(1.0F,calcul.diviserNaturelConsole())
    }
    @Test
    fun diviserNaturelConsole2() {
        gererDivi.division(2,0)
        assertThrows(ArithmeticException::class.java){calcul.diviserNaturelConsole()}
    }

    @Test
    fun diviserNaturelConsole3() {
        gererDivi.division(2,-2)
        assertThrows(ArithmeticException::class.java){calcul.diviserNaturelConsole()}
    }

    @Test
    fun factorielleConsole() {
        var res : Int = 4
        fact.factorielle(2)
        assertEquals(res, 4)
    }
    @Test
    fun facto_Verif_Execp_Illegal(){
        assertThrows(IllegalArgumentException::class.java){
            fact.factorielle(-8)
        }
    }
    @Test
    fun facto_Verif_Execp_Arithmetic(){
        assertThrows(ArithmeticException::class.java){
            fact.factorielle(55)
        }
    }
    @ParameterizedTest
    @MethodSource("facto_arg")
    fun facto_mutli(n : Int,res : Any,message : String=""){
        if (res is Int){
            assertEquals(res,fact.factorielle(n))
        }
        if(res is IllegalArgumentException){
            assertThrows(IllegalArgumentException::class.java){
                fact.factorielle(n)
            }
        }
        if (res is ArithmeticException){
            assertThrows(ArithmeticException::class.java){
                fact.factorielle(n)
            }
        }
    }
     companion object{
         @JvmStatic
         fun facto_arg(): Stream<Arguments>{
             return Stream.of(
                 of(1,1,""),
                 of(-5, IllegalArgumentException::class.java),
                 of(10,3628800),
                 of(89,ArithmeticException::class.java),
                 of(2 shl 6,ArithmeticException::class.java),
                 of(112,ArithmeticException::class.java),
                 of(12,479001600),
                 of(5,120)
             )
         }
     }


}
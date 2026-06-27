package but1.iut.r203

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.of
import org.junit.jupiter.params.provider.MethodSource

import java.util.stream.Stream

class OperationsUnairesTest {
    var Factorielle = OperationsUnaires()
    @Test
    fun fact1(){
        assertThrows(IllegalArgumentException::class.java){
            Factorielle.factorielle(-1)
        }
    }
    @Test
    fun fact2(){
        assertThrows(ArithmeticException::class.java){
            Factorielle.factorielle(13)
        }
    }
    @Test
    fun fact3(){
        assertEquals(1,Factorielle.factorielle(0))
    }
    @Test
    fun fact4(){
        assertEquals(6,Factorielle.factorielle(3))
    }
    @Test
    fun factorielle() {
        assertEquals(120,Factorielle.factorielle(5))
    }
    @ParameterizedTest
    @MethodSource("valeur")
    fun facto_para(num: Int,res : Any , message : String) {
        if (res is Int){
            assertEquals(res,Factorielle.factorielle(num),message)
        }
        if (res is IllegalArgumentException){
            assertThrows(IllegalArgumentException::class.java){
                Factorielle.factorielle(num)
            }
        }
        if(res is ArithmeticException){
            assertThrows(ArithmeticException::class.java){
                Factorielle.factorielle(num)
            }
        }

    }

    companion object{
        @JvmStatic
        fun valeur(): Stream<Arguments>{
            return Stream.of(
                of(5,120,""),
                of(2,2,""),
                of(5,120,""),
                of(0,1,""),
                of(13, ArithmeticException::class.java,""),
                of(-50, IllegalArgumentException::class.java,""),
            )
        }
    }


}
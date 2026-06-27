package but1.iut.r203

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ListeNotesTest {
    var liste  : IntArray = intArrayOf()
    var op = ListeNotes(liste)

    @Test
    fun DT1() {
        liste = intArrayOf()
        assertEquals(0.0F, op.moyenne())
    }
    @Test
    fun DT2() {
        liste= intArrayOf(0)
        op = ListeNotes(liste)
        assertEquals(0.0F,op.moyenne()
        )
    }
    @Test
    fun DT3() {
        liste= intArrayOf(0,0,0)
        op = ListeNotes(liste)
        assertEquals(0.0F,op.moyenne())
    }
    @Test
    //normal
    fun DT4() {
        liste= intArrayOf(5)
        op = ListeNotes(liste)
        assertEquals(5.0F,op.moyenne())
    }
    @Test
    //normal
    fun DT5() {
        liste= intArrayOf(5,5)
        op = ListeNotes(liste)
        assertEquals(5.0F,op.moyenne())
    }
    @Test
    //normal
    fun DT6() {
        liste= intArrayOf(10,5)
        op = ListeNotes(liste)
        assertEquals(7.5F,op.moyenne())
    }
    // regard la photo 20260526_163048
    @Test
    fun nb_occuen1(){
        liste= intArrayOf()
        op = ListeNotes(liste)
        assertThrows(IllegalArgumentException::class.java){
            op.nombreOccurence(-5)
        }
    }
    @Test
    fun nb_occuen2(){
        liste= intArrayOf()
        op = ListeNotes(liste)
        assertThrows(IllegalArgumentException::class.java){
            op.nombreOccurence(50)
        }
    }
    @Test
    fun nb_occuen3(){
        liste= intArrayOf()
        op = ListeNotes(liste)
        assertEquals(0, op.nombreOccurence(5))
    }
    @Test
    fun nb_occuen4(){
        liste= intArrayOf(5)
        op = ListeNotes(liste)
        assertEquals(1, op.nombreOccurence(5))
    }
    @Test
    fun nb_occuen5(){
        liste= intArrayOf(5,5)
        op = ListeNotes(liste)
        assertEquals(2, op.nombreOccurence(5))
    }
    @Test
    fun nb_occuen6(){
        liste= intArrayOf(5,0,5)
        op = ListeNotes(liste)
        assertEquals(2, op.nombreOccurence(5))
    }
    @Test
    fun nb_occuen7(){
        liste= intArrayOf(0,5,0,5)
        op = ListeNotes(liste)
        assertEquals(2, op.nombreOccurence(5))
    }
    @Test
    fun nb_occuen8(){
        liste= intArrayOf(0,5,0,5)
        op = ListeNotes(liste)
        assertEquals(0, op.nombreOccurence(6))
    }

}
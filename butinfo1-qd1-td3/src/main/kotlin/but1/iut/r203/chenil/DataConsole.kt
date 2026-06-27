package but1.iut.r203.chenil;
import java.time.LocalDate

 class DataConsole : DateProvider  {
      override fun getDate(): LocalDate {
         var dateChoisie : LocalDate
         print("Année ? ")
         var anneeConsole = Integer.valueOf(readLine())
         print("Mois ? ")
         var moisConsole = Integer.valueOf(readLine())
         print("Jour ? ")
         var jourConsole = Integer.valueOf(readLine())

         dateChoisie = LocalDate.of(anneeConsole, moisConsole, jourConsole)
         return dateChoisie
     }
 }

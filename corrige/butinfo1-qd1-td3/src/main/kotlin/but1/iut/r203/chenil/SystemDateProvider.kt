package but1.iut.r203.chenil

import java.time.LocalDate

object SystemDateProvider : DateProvider {
    override fun getDate(): LocalDate = LocalDate.now()
}

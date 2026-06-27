package but1.iut.r203.chenil

import java.time.LocalDate

class SystemDateProvider : DateProvider {
    override fun getDate(): LocalDate {
        return LocalDate.now()
    }
}

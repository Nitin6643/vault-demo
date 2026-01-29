package com.example.deletejob.service

import com.example.deletejob.config.StartDateConfigProvider
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class DeleteJobService(
    private val startDateProvider: StartDateConfigProvider
) {

    fun runJob() {

        val start = startDateProvider.getStartDate()

        var date = LocalDate.of(start.startYear, start.startMonth, 1)
        val endDate = date.minusYears(10)

        while (date.isAfter(endDate)) {
            println("Calling API for ${date.monthValue}/${date.year}")
            // TODO: IF DLETE API IS NOT WORKING WE NEED TO LOG THE API REQUST
            date = date.minusMonths(1)
        }
    }
}

date 1 26
enddate 1 16
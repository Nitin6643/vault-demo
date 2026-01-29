package com.example.deletejob.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class VaultStartConfig(

    @Value("\${startYear:}")
    private val startYear: String,

    @Value("\${startMonth:}")
    private val startMonth: String
) {
    fun hasStartYear() = startYear.isNotBlank()
    fun hasStartMonth() = startMonth.isNotBlank()

    fun getStartYear() = startYear.toInt()
    fun getStartMonth() = startMonth.toInt()
}

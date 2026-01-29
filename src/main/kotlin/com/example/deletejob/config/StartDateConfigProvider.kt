package com.example.deletejob.config

import org.springframework.stereotype.Component

@Component
class StartDateConfigProvider(
    private val vaultConfig: VaultStartConfig,
    private val jsonLoader: JsonStartConfigLoader
) {

    fun getStartDate(): StartDateConfig {

        val json = jsonLoader.load()

        val year = if (vaultConfig.hasStartYear())
            vaultConfig.getStartYear()
        else
            json.startYear

        val month = if (vaultConfig.hasStartMonth())
            vaultConfig.getStartMonth()
        else
            json.startMonth

        require(month in 1..12) {
            "startMonth must be between 1 and 12"
        }

        return StartDateConfig(year, month)
    }
}

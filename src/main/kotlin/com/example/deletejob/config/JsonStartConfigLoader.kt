package com.example.deletejob.config

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import org.springframework.stereotype.Component
import java.io.File

@Component
class JsonStartConfigLoader {

    private val mapper = jacksonObjectMapper()

    fun load(): StartDateConfig {
        val file = File("src/main/resources/config/delete-start-config.json")
        return mapper.readValue(file, StartDateConfig::class.java)
    }
}

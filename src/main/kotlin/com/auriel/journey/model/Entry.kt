package com.auriel.journey.model

import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID

data class Entry(
    val day: LocalDate,
    val time: LocalTime,
    val text: String = "",
    val id: String = UUID.randomUUID().toString()
) {
    fun edited(body: String, clock: LocalTime): Entry {
        require(body.isNotBlank())
        return copy(text = body.trim(), time = clock)
    }
}

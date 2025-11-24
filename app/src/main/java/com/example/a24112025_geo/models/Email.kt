package com.example.a24112025_geo.models

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class Email(
    val userName: String,
    val mainText : String,
    val subject: String ?= null,
    val time: String = LocalDateTime.now().format(
        DateTimeFormatter.ofPattern("HH:mm")
    )
)

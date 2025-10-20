package ru.vlyashuk.testapp.response

import kotlinx.serialization.Serializable

@Serializable
data class Hair(
    val color: String,
    val type: String
)
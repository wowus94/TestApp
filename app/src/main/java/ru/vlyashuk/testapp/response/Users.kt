package ru.vlyashuk.testapp.response

import kotlinx.serialization.Serializable

@Serializable
data class Users(
    val limit: Int,
    val skip: Int,
    val total: Int,
    val users: List<User>
)
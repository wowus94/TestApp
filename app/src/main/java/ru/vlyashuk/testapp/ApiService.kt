package ru.vlyashuk.testapp

import retrofit2.http.GET
import retrofit2.http.Query
import ru.vlyashuk.testapp.response.Users

interface ApiService {

    @GET("users")
    suspend fun getUsers(
        @Query("limit") limit: Int = 15
    ): Users
}
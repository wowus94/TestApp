package ru.vlyashuk.testapp

import ru.vlyashuk.testapp.response.Users

class UserRepository {

    private val apiService = RetrofitInstance.api

    suspend fun getUsers(): Users {
        return apiService.getUsers()
    }
}
package ru.vlyashuk.testapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository = UserRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val response = async(Dispatchers.IO) {
                    repository.getUsers()
                }
                val users = response.await()
                _uiState.value = UserUiState.Success(users.users)
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }
}
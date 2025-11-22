package com.swarajaya.productapplication.auth.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swarajaya.productapplication.auth.data.dto.LoginRequestDto
import com.swarajaya.productapplication.auth.domain.model.User
import com.swarajaya.productapplication.auth.domain.usecase.DoLoginUseCase
import com.swarajaya.productapplication.core.domain.usecase.GetTokenUseCase
import com.swarajaya.productapplication.core.domain.usecase.SaveTokenUseCase
import com.swarajaya.productapplication.core.presentation.ResultEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val doLoginUseCase: DoLoginUseCase,
    private val saveTokenUseCase: SaveTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase
) : ViewModel() {

    private val _loginState =
        MutableStateFlow<ResultEvent<User>>(ResultEvent.Idle) // Start with Idle
    val loginState = _loginState.asStateFlow()

    fun performLogin(username: String, password: String) {
        val loginRequest = LoginRequestDto(username = username, password = password)

        doLoginUseCase(loginRequest).onEach { result ->
            _loginState.value = result
        }.launchIn(viewModelScope)
    }

    fun checkSession(): Flow<Boolean> {
        return getTokenUseCase.invoke().map { token ->
            !token.isNullOrBlank()
        }
    }

    fun saveToken(token: String) {
        viewModelScope.launch {
            saveTokenUseCase.invoke(token)
        }
    }
}
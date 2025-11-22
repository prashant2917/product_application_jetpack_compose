package com.swarajaya.productapplication.auth.domain.repository

import com.swarajaya.productapplication.auth.data.dto.LoginRequestDto
import com.swarajaya.productapplication.auth.domain.model.User
import com.swarajaya.productapplication.core.presentation.ResultEvent
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun login(loginRequest: LoginRequestDto): Flow<ResultEvent<User>>
}
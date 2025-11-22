package com.swarajaya.productapplication.auth.domain.usecase


import com.swarajaya.productapplication.auth.data.dto.LoginRequestDto
import com.swarajaya.productapplication.auth.domain.model.User
import com.swarajaya.productapplication.auth.domain.repository.AuthRepository
import com.swarajaya.productapplication.core.presentation.ResultEvent
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DoLoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(loginRequest: LoginRequestDto): Flow<ResultEvent<User>> {
        return authRepository.login(loginRequest)
    }
}
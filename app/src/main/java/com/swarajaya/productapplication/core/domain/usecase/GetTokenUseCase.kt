package com.swarajaya.productapplication.core.domain.usecase

import com.swarajaya.productapplication.core.data.SessionManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTokenUseCase @Inject constructor(private val sessionManager: SessionManager) {

    operator fun invoke(): Flow<String?> {
        return sessionManager.tokenFlow
    }
}
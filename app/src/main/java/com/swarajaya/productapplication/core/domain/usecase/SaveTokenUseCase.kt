package com.swarajaya.productapplication.core.domain.usecase

import com.swarajaya.productapplication.core.data.SessionManager
import javax.inject.Inject

class SaveTokenUseCase @Inject constructor(val sessionManager: SessionManager) {

    suspend operator fun invoke(token: String) {
        sessionManager.saveToken(token)
    }
}
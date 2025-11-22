package com.swarajaya.productapplication.auth.data.repository


import com.swarajaya.productapplication.auth.data.dto.LoginRequestDto
import com.swarajaya.productapplication.auth.domain.model.User
import com.swarajaya.productapplication.auth.domain.repository.AuthRepository
import com.swarajaya.productapplication.core.data.ApiErrorException
import com.swarajaya.productapplication.core.domain.StringProvider
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.network.domain.ProductApiService
import com.swarajaya.productapplication.utils.AppLogger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val apiService: ProductApiService,
    private val stringProvider: StringProvider
) : AuthRepository {
    override fun login(loginRequest: LoginRequestDto): Flow<ResultEvent<User>> = flow {
        emit(ResultEvent.Loading)
        try {
            val responseDto = apiService.login(loginRequest)
            // Convert DTO to domain model before emitting success
            emit(ResultEvent.Success(responseDto.toUser()))
        } catch (httpException: HttpException) {
            emit(
                ResultEvent.Error(
                    ApiErrorException.getErrorMessage(
                        stringProvider,
                        httpException
                    )
                )
            )
        } catch (ioException: IOException) {
            // Handle network errors (e.g., no internet connection)
            emit(ResultEvent.Error(ApiErrorException.getErrorMessage(stringProvider, ioException)))
        } catch (exception: Exception) {
            AppLogger.error(message = "Login failed: ${exception.message}")
            emit(ResultEvent.Error(ApiErrorException.getErrorMessage(stringProvider, exception)))
        }
    }
}

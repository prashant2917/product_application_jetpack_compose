package com.swarajaya.productapplication.core.data

import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.core.domain.StringProvider
import com.swarajaya.productapplication.network.data.ApiError
import com.swarajaya.productapplication.utils.AppLogger
import com.swarajaya.productapplication.utils.JsonUtils
import retrofit2.HttpException
import java.io.IOException

object ApiErrorException {

    private fun getRetrofitHttpExceptionMessage(exception: HttpException): String {
        val errorBody = exception.response()?.errorBody()?.string()
        AppLogger.debug(message = "HttpException errorBody: $errorBody")
        var errorMessage = ""
        if (errorBody != null) {

            // Attempt to parse the errorBody if you expect a specific JSON structure for errors
            // For example, if your API returns errors like: {"error": "Invalid credentials"} or {"message": ...}
            val apiError: ApiError? = JsonUtils.jsonToModelConverter(errorBody)

            if (apiError?.message != null && apiError.message.isNotEmpty()) {
                errorMessage = apiError.message
            }
        }
        return errorMessage
    }

    fun getErrorMessage(stringProvider: StringProvider, exception: Exception?): String {
        return when (exception) {
            is HttpException -> getRetrofitHttpExceptionMessage(exception)
            is IOException -> stringProvider.getString(R.string.str_no_internet_message)
            else -> stringProvider.getString(R.string.str_common_network_error_message)
        }
    }
}
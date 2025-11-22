package com.swarajaya.productapplication.core.presentation

sealed class ResultEvent<out T> {
    data class Success<out T>(val data: T) : ResultEvent<T>()
    data class Error(val message: String, val code: Int? = null) : ResultEvent<Nothing>()
    object Loading : ResultEvent<Nothing>()

    object Idle : ResultEvent<Nothing>()
}

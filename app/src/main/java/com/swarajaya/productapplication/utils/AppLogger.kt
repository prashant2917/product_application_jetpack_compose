package com.swarajaya.productapplication.utils

import android.util.Log
import com.swarajaya.productapplication.main.ProductApplication
import javax.inject.Singleton

@Singleton
object AppLogger {
val LOG_TAG = ProductApplication::class.java.name

    fun debug(tag : String = LOG_TAG, message: String) {
        Log. d(tag, message)
    }

    fun error(tag : String = LOG_TAG, message: String) {
        Log.e(tag, message)
    }

    fun debug(tag : String = LOG_TAG, message: String, throwable: Throwable) {
        Log. d(tag, message, throwable)
    }

    fun error(tag : String = LOG_TAG, message: String, throwable: Throwable) {
        Log.e(tag, message, throwable)
    }



}
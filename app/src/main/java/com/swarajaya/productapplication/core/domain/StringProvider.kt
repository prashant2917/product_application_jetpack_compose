package com.swarajaya.productapplication.core.domain

interface StringProvider {
    fun getString(resId: Int): String
    fun getString(resId: Int, vararg args: Any): String
}

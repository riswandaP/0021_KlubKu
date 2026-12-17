package com.example.klubku.viewmodel

import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

fun pesanError(e: Exception): String = when (e) {
    is HttpException -> try {
        JSONObject(e.response()!!.errorBody()!!.string()).getString("message")
    } catch (x: Exception) {
        "Terjadi kesalahan (${e.code()})"
    }
    is IOException -> "Server tidak dapat dijangkau"
    else -> "Terjadi kesalahan"
}

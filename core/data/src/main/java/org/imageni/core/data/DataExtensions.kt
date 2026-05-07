package org.imageni.core.data

sealed class ApiResult<out T> {

    data class Success<T>(val data: T) : ApiResult<T>()

    data class Error(val code: Int, val msg: String) : ApiResult<Nothing>()
}

fun <T> ApiResult<T>.onSuccess(action: (value: T) -> Unit): ApiResult<T> {
    return this
}

fun <T> ApiResult<T>.onFailure(): ApiResult<T> {
    return this
}


package com.example.myenglishapp.utils

import com.example.myenglishapp.datasource.ResponseStatus
import com.example.myenglishapp.datasource.StatusClass
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun <T> handleRequest(
    block: suspend () -> ResponseStatus<T>,
    onSuccess: (T) -> Unit,
    onError: () -> Unit,
) {
    val result = withContext(Dispatchers.IO) { block() }
    when (result.status) {
        StatusClass.Success -> result.data?.let(onSuccess) ?: run {
            onError()
        }

        StatusClass.Error -> {
            onError()
        }

        else -> Unit
    }
}
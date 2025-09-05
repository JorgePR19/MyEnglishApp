package com.example.myenglishapp.datasource

import coil.network.HttpException
import com.example.myenglishapp.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.UnknownHostException

suspend fun <T> makeNetWorkCall(
    call: suspend () -> T
): ResponseStatus<T> = withContext(Dispatchers.IO) {
    try {
        ResponseStatus.success(call())
    } catch (e: UnknownHostException) {
        ResponseStatus.error(R.string.unknow_host_exepcion)
    } catch (e: HttpException) {
        val errorMessage = R.string.unknow_error
        ResponseStatus.error(errorMessage)
    } catch (e: Exception) {
        val errorMessage = R.string.unknow_error
        ResponseStatus.error(errorMessage)
    }
}
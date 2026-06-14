package com.example.serieshub.data.remote

import com.example.serieshub.utils.Resource
import retrofit2.Response

abstract class BaseDataSource {
    protected suspend fun <T> getResult(call: suspend () -> Response<T>): Resource<T> {
        try {
            val result = call()
            if (result.isSuccessful) {
                val body = result.body()
                if (body != null) return Resource.success(body)
            }
            return Resource.error("Network call has failed: ${result.message()} ${result.code()}")
        } catch (e: Exception) {
            return Resource.error("Network call has failed: ${e.localizedMessage ?: e.toString()}")
        }
    }
}
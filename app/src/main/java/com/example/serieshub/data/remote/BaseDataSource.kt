package com.example.serieshub.data.remote

import com.example.serieshub.utils.Resource
import retrofit2.Response

/**
 * Abstract base class for remote data sources.
 *
 * Provides a generic helper method to execute network calls and wrap the results
 * in a [Resource] object, handling success, error, and exception cases.
 */
abstract class BaseDataSource {
    /**
     * Executes a network [call] and converts the Retrofit [Response] into a [Resource].
     *
     * @param T The type of data expected from the API.
     * @param call A suspend function that returns a Retrofit Response.
     * @return A [Resource] containing the success data or an error message.
     */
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
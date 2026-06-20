package com.example.serieshub.utils

/**
 * Sealed class representing the status of a data operation (Network/DB).
 *
 * @property data The data resulting from the operation, if any.
 */
sealed class Status<out T>(val data: T? = null)

/** Operation was successful. */
class Success<T>(data: T) : Status<T>(data)

/** Operation failed. @property message Description of the error. */
class Error<T>(val message: String, data: T? = null) : Status<T>(data)

/** Operation is in progress. */
class Loading<T>(data: T? = null) : Status<T>(data)

/**
 * A wrapper class that holds a value with its loading status.
 *
 * Inspired by Architecture Components' guide to app architecture.
 * Provides static helper methods to create Success, Error, and Loading states.
 */
class Resource<out T> private constructor(val status: Status<T>) {
    companion object {
        /** Creates a [Resource] with a [Success] status. */
        fun <T> success(data: T) = Resource(Success(data))
        
        /** Creates a [Resource] with an [Error] status. */
        fun <T> error(message: String, data: T? = null) = Resource(Error(message, data))
        
        /** Creates a [Resource] with a [Loading] status. */
        fun <T> loading(data: T? = null) = Resource(Loading(data))
    }
}
package com.example.serieshub.utils

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.map
import kotlinx.coroutines.Dispatchers

/**
 * Orchestrates the "Offline-First" data access strategy.
 *
 * This function handles the logic of:
 * 1. Emitting a loading state.
 * 2. Emitting the current local database data.
 * 3. Fetching updated data from the remote source.
 * 4. Saving the remote data to the local database (which automatically updates the emitted UI data).
 * 5. Handling errors and potentially falling back to cached local data.
 *
 * @param T Type of data stored in Local DB.
 * @param A Type of data returned from Remote API.
 * @param localDbFetch Lambda to fetch data from Local DB.
 * @param remoteDbFetch Lambda to fetch data from Remote API.
 * @param localDbSave Lambda to save API data into Local DB.
 */
fun <T, A> performFetchingAndSaving(
    localDbFetch: () -> LiveData<T>,
    remoteDbFetch: suspend () -> Resource<A>,
    localDbSave: suspend (A) -> Unit
): LiveData<Resource<T>> = liveData(Dispatchers.IO) {
    emit(Resource.loading())

    val source = localDbFetch().map { Resource.success(it) }
    emitSource(source)

    val fetchResource = remoteDbFetch()
    if (fetchResource.status is Success) {
        localDbSave(fetchResource.status.data!!)
    } else if (fetchResource.status is Error) {
        emit(Resource.error(fetchResource.status.message ?: "Unknown Error"))
        emitSource(source)
    }
}
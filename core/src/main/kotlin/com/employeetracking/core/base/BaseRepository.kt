package com.employeetracking.core.base

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

abstract class BaseRepository {
    
    protected fun <T> safeApiCall(apiCall: suspend () -> T): Flow<Result<T>> = flow {
        emit(Result.success(apiCall()))
    }.catch { exception ->
        emit(Result.failure(exception))
    }
}

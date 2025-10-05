package com.employeetracking.core.base

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

abstract class BaseUseCase<in P, R> {
    
    operator fun invoke(parameters: P): Flow<Result<R>> = flow {
        emit(Result.success(execute(parameters)))
    }.catch { exception ->
        emit(Result.failure(exception))
    }
    
    protected abstract suspend fun execute(parameters: P): R
}

abstract class BaseUseCaseNoParams<R> {
    
    operator fun invoke(): Flow<Result<R>> = flow {
        emit(Result.success(execute()))
    }.catch { exception ->
        emit(Result.failure(exception))
    }
    
    protected abstract suspend fun execute(): R
}

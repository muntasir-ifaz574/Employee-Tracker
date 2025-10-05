package com.employeetracking.core.network

import com.employeetracking.core.utils.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.Response
import javax.inject.Inject

/**
 * Base API client that provides common functionality for all API operations
 * Handles common patterns like error handling, logging, and response processing
 */
abstract class BaseApiClient @Inject constructor(
    protected val logger: Logger
) {
    
    /**
     * Executes a GET request
     */
    protected suspend fun <T> executeGet(
        url: String,
        headers: Map<String, String> = emptyMap(),
        responseType: Class<T>
    ): Flow<ApiResponse<T>> = flow {
        try {
            logger.d("GET Request: $url")
            val response = performGet(url, headers, responseType)
            emit(processResponse(response))
        } catch (e: Exception) {
            logger.e("GET Request failed: $url", e)
            emit(ApiResponse.Error(e))
        }
    }
    
    /**
     * Executes a POST request
     */
    protected suspend fun <T> executePost(
        url: String,
        body: Any? = null,
        headers: Map<String, String> = emptyMap(),
        responseType: Class<T>
    ): Flow<ApiResponse<T>> = flow {
        try {
            logger.d("POST Request: $url")
            val response = performPost(url, body, headers, responseType)
            emit(processResponse(response))
        } catch (e: Exception) {
            logger.e("POST Request failed: $url", e)
            emit(ApiResponse.Error(e))
        }
    }
    
    /**
     * Executes a PUT request
     */
    protected suspend fun <T> executePut(
        url: String,
        body: Any? = null,
        headers: Map<String, String> = emptyMap(),
        responseType: Class<T>
    ): Flow<ApiResponse<T>> = flow {
        try {
            logger.d("PUT Request: $url")
            val response = performPut(url, body, headers, responseType)
            emit(processResponse(response))
        } catch (e: Exception) {
            logger.e("PUT Request failed: $url", e)
            emit(ApiResponse.Error(e))
        }
    }
    
    /**
     * Executes a DELETE request
     */
    protected suspend fun <T> executeDelete(
        url: String,
        headers: Map<String, String> = emptyMap(),
        responseType: Class<T>
    ): Flow<ApiResponse<T>> = flow {
        try {
            logger.d("DELETE Request: $url")
            val response = performDelete(url, headers, responseType)
            emit(processResponse(response))
        } catch (e: Exception) {
            logger.e("DELETE Request failed: $url", e)
            emit(ApiResponse.Error(e))
        }
    }
    
    /**
     * Executes a PATCH request
     */
    protected suspend fun <T> executePatch(
        url: String,
        body: Any? = null,
        headers: Map<String, String> = emptyMap(),
        responseType: Class<T>
    ): Flow<ApiResponse<T>> = flow {
        try {
            logger.d("PATCH Request: $url")
            val response = performPatch(url, body, headers, responseType)
            emit(processResponse(response))
        } catch (e: Exception) {
            logger.e("PATCH Request failed: $url", e)
            emit(ApiResponse.Error(e))
        }
    }
    
    // Abstract methods to be implemented by concrete API clients
    protected abstract suspend fun <T> performGet(
        url: String,
        headers: Map<String, String>,
        responseType: Class<T>
    ): Response<T>
    
    protected abstract suspend fun <T> performPost(
        url: String,
        body: Any?,
        headers: Map<String, String>,
        responseType: Class<T>
    ): Response<T>
    
    protected abstract suspend fun <T> performPut(
        url: String,
        body: Any?,
        headers: Map<String, String>,
        responseType: Class<T>
    ): Response<T>
    
    protected abstract suspend fun <T> performDelete(
        url: String,
        headers: Map<String, String>,
        responseType: Class<T>
    ): Response<T>
    
    protected abstract suspend fun <T> performPatch(
        url: String,
        body: Any?,
        headers: Map<String, String>,
        responseType: Class<T>
    ): Response<T>
    
    /**
     * Processes the response and converts it to ApiResponse
     */
    private fun <T> processResponse(response: Response<T>): ApiResponse<T> {
        return if (response.isSuccessful) {
            response.body()?.let { body ->
                ApiResponse.Success(body)
            } ?: ApiResponse.Error(Exception("Response body is null"))
        } else {
            ApiResponse.Error(
                Exception("HTTP ${response.code()}: ${response.message()}")
            )
        }
    }
}

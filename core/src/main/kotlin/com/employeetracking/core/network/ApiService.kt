package com.employeetracking.core.network

import retrofit2.Response
import retrofit2.http.*

/**
 * Base interface for REST API operations
 * Provides common CRUD operations that can be extended by specific API services
 */
interface ApiService {
    
    @GET
    suspend fun get(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap()): Response<String>
    
    @GET
    suspend fun <T> get(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<T>
    
    @POST
    suspend fun post(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<String>
    
    @POST
    suspend fun <T> post(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<T>
    
    @PUT
    suspend fun put(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<String>
    
    @PUT
    suspend fun <T> put(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<T>
    
    @DELETE
    suspend fun delete(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap()): Response<String>
    
    @DELETE
    suspend fun <T> delete(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap()): Response<T>
    
    @PATCH
    suspend fun patch(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<String>
    
    @PATCH
    suspend fun <T> patch(@Url url: String, @HeaderMap headers: Map<String, String> = emptyMap(), @Body body: Any? = null): Response<T>
}

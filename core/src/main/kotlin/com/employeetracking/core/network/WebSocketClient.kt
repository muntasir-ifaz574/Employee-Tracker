package com.employeetracking.core.network

import com.employeetracking.core.utils.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import okhttp3.*
import okio.ByteString
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * WebSocket client for real-time communication
 * Handles connection, reconnection, and message sending/receiving
 */
@Singleton
class WebSocketClient @Inject constructor(
    private val logger: Logger
) {
    
    private var webSocket: WebSocket? = null
    private var client: OkHttpClient? = null
    private var isConnected = false
    
    private val _connectionState = MutableSharedFlow<ConnectionState>()
    val connectionState: SharedFlow<ConnectionState> = _connectionState.asSharedFlow()
    
    private val _messages = MutableSharedFlow<WebSocketMessage>()
    val messages: SharedFlow<WebSocketMessage> = _messages.asSharedFlow()
    
    /**
     * Connects to WebSocket server
     */
    suspend fun connect(url: String, headers: Map<String, String> = emptyMap()) {
        try {
            logger.d("Connecting to WebSocket: $url")
            
            client = OkHttpClient.Builder()
                .readTimeout(0, TimeUnit.MILLISECONDS)
                .writeTimeout(0, TimeUnit.MILLISECONDS)
                .build()
            
            val request = Request.Builder()
                .url(url)
                .apply {
                    headers.forEach { (key, value) ->
                        addHeader(key, value)
                    }
                }
                .build()
            
            webSocket = client?.newWebSocket(request, createWebSocketListener())
            _connectionState.emit(ConnectionState.Connecting)
            
        } catch (e: Exception) {
            logger.e("WebSocket connection failed", e)
            _connectionState.emit(ConnectionState.Disconnected(e.message))
        }
    }
    
    /**
     * Disconnects from WebSocket server
     */
    suspend fun disconnect() {
        try {
            webSocket?.close(1000, "Normal closure")
            client?.dispatcher?.executorService?.shutdown()
            isConnected = false
            _connectionState.emit(ConnectionState.Disconnected())
            logger.d("WebSocket disconnected")
        } catch (e: Exception) {
            logger.e("Error disconnecting WebSocket", e)
        }
    }
    
    /**
     * Sends a text message
     */
    suspend fun sendMessage(message: String): Boolean {
        return try {
            if (isConnected && webSocket != null) {
                val success = webSocket?.send(message) ?: false
                if (success) {
                    logger.d("Message sent: $message")
                } else {
                    logger.w("Failed to send message: $message")
                }
                success
            } else {
                logger.w("WebSocket not connected, cannot send message")
                false
            }
        } catch (e: Exception) {
            logger.e("Error sending message", e)
            false
        }
    }
    
    /**
     * Sends a binary message
     */
    suspend fun sendMessage(bytes: ByteString): Boolean {
        return try {
            if (isConnected && webSocket != null) {
                val success = webSocket?.send(bytes) ?: false
                if (success) {
                    logger.d("Binary message sent")
                } else {
                    logger.w("Failed to send binary message")
                }
                success
            } else {
                logger.w("WebSocket not connected, cannot send binary message")
                false
            }
        } catch (e: Exception) {
            logger.e("Error sending binary message", e)
            false
        }
    }
    
    /**
     * Creates WebSocket listener
     */
    private fun createWebSocketListener(): WebSocketListener {
        return object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                super.onOpen(webSocket, response)
                isConnected = true
                logger.d("WebSocket connected")
                _connectionState.tryEmit(ConnectionState.Connected)
            }
            
            override fun onMessage(webSocket: WebSocket, text: String) {
                super.onMessage(webSocket, text)
                logger.d("WebSocket message received: $text")
                _messages.tryEmit(WebSocketMessage.Text(text))
            }
            
            override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
                super.onMessage(webSocket, bytes)
                logger.d("WebSocket binary message received")
                _messages.tryEmit(WebSocketMessage.Binary(bytes))
            }
            
            override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
                super.onClosing(webSocket, code, reason)
                logger.d("WebSocket closing: $code - $reason")
                isConnected = false
                _connectionState.tryEmit(ConnectionState.Disconnecting)
            }
            
            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                super.onClosed(webSocket, code, reason)
                logger.d("WebSocket closed: $code - $reason")
                isConnected = false
                _connectionState.tryEmit(ConnectionState.Disconnected())
            }
            
            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                super.onFailure(webSocket, t, response)
                logger.e("WebSocket failure", t)
                isConnected = false
                _connectionState.tryEmit(ConnectionState.Disconnected(t.message))
            }
        }
    }
    
    /**
     * Checks if WebSocket is connected
     */
    fun isConnected(): Boolean = isConnected
}

/**
 * WebSocket connection states
 */
sealed class ConnectionState {
    object Connecting : ConnectionState()
    object Connected : ConnectionState()
    object Disconnecting : ConnectionState()
    data class Disconnected(val reason: String? = null) : ConnectionState()
}

/**
 * WebSocket message types
 */
sealed class WebSocketMessage {
    data class Text(val content: String) : WebSocketMessage()
    data class Binary(val content: ByteString) : WebSocketMessage()
}

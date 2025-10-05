package com.employeetracking.domain.repositories

import kotlinx.coroutines.flow.Flow

interface MessagingRepository {
    suspend fun sendMessage(recipientId: String, message: String): Result<Unit>
    suspend fun getMessages(conversationId: String): Result<List<Message>>
    fun subscribeToMessages(): Flow<Message>
    suspend fun markMessageAsRead(messageId: String): Result<Unit>
    suspend fun getConversations(): Result<List<Conversation>>
}

data class Message(
    val id: String,
    val senderId: String,
    val recipientId: String,
    val content: String,
    val timestamp: Long,
    val isRead: Boolean = false,
    val messageType: MessageType = MessageType.TEXT
)

data class Conversation(
    val id: String,
    val participantIds: List<String>,
    val lastMessage: Message?,
    val unreadCount: Int = 0
)

enum class MessageType {
    TEXT,
    IMAGE,
    LOCATION,
    ALERT
}

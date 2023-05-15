package ca.sxxxi.messages.room.relations

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Relation
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.Message

data class ConversationWithMessages (
	@Embedded val conversation: Conversation,
	@Relation(
		parentColumn = "conversationId",
		entityColumn = "conversationId"
	)
	val messages: List<Message>
)
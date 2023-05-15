package ca.sxxxi.messages.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import ca.sxxxi.messages.constants.ConversationType
import java.time.LocalDateTime

@Entity
data class Conversation (
	@PrimaryKey val conversationId: Long? = null,
	val title: String? = null,
	val type: ConversationType,
	val dateCreated: String = LocalDateTime.now().toString()
)
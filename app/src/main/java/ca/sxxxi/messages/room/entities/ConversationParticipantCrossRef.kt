package ca.sxxxi.messages.room.entities

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
	primaryKeys = ["conversationId", "userId"],
	foreignKeys = [ForeignKey(
		entity = Conversation::class,
		parentColumns = ["conversationId"],
		childColumns = ["conversationId"]
	), ForeignKey(
		entity = UserInfo::class,
		parentColumns = ["userId"],
		childColumns = ["userId"]
	)]
)
data class ConversationParticipantCrossRef(
	val conversationId: Long,
	val userId: Long
)

package ca.sxxxi.messages.room.relations

import androidx.room.DatabaseView
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Junction
import androidx.room.Relation
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.ConversationParticipantCrossRef
import ca.sxxxi.messages.room.entities.UserInfo

/**
 * Use to identify unique conversations.
 */
data class ConversationWithParticipants(
	@Embedded val conversation: Conversation,
	@Relation(
		associateBy = Junction(ConversationParticipantCrossRef::class),
		parentColumn = "conversationId",
		entityColumn = "userId"
	)
	val participants: List<UserInfo>
)
package ca.sxxxi.messages.room.relations

import androidx.room.DatabaseView
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Junction
import androidx.room.Relation
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.ConversationParticipantCrossRef
import ca.sxxxi.messages.room.entities.UserInfo

data class UserWithConversations(
	@Embedded val user: UserInfo,
	@Relation(
		associateBy = Junction(ConversationParticipantCrossRef::class),
		entity = Conversation::class,
		parentColumn = "userId",
		entityColumn = "conversationId"
	)
	val conversations: List<ConversationWithParticipants>
)
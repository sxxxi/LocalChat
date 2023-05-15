package ca.sxxxi.messages.room.dao;

import android.util.Log
import androidx.room.Dao;
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import ca.sxxxi.messages.constants.ConversationType
import ca.sxxxi.messages.exceptions.DirectMessageExceptions
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.ConversationParticipantCrossRef
import ca.sxxxi.messages.room.entities.UserInfo
import ca.sxxxi.messages.room.relations.ConversationWithParticipants
import ca.sxxxi.messages.room.relations.UserWithConversations
import kotlinx.coroutines.flow.Flow

@Dao
abstract class ConversationDao {
	@Transaction
	@Query("SELECT * FROM Conversation")
	abstract fun getConversationAndParticipants(): Flow<List<ConversationWithParticipants>>

	@Transaction
	@Query("SELECT * FROM UserInfo WHERE userId = :userId")
	abstract fun getUserConversationsByUid(userId: Long): Flow<UserWithConversations>

	@Query("SELECT * FROM UserInfo WHERE userId = :userId")
	abstract fun getUserById(userId: Long): UserInfo?

//	@Transaction
//	@Insert(onConflict = OnConflictStrategy.IGNORE)
//	abstract fun insertUserConversations(userConversations: UserWithConversations)

	@Insert
	@Transaction
	open fun newGroupChat(groupName: String? = null, participants: Set<UserInfo>) {
		val insertedConv = newConversation(
			Conversation(type = ConversationType.GROUP, title = groupName)
		)
		val insertedUsers = mutableListOf<Long>()

		// Make sure participants exist
		participants.forEach { u ->
			// If userId is null or user doesn't exist
			if (!(u.userId != null && userExists(u.userId))) {
				insertedUsers.add(newUserInfo(u))
			} else {
				insertedUsers.add(u.userId)
			}
		}

		// Update participants (user-conversation)
		val relations = mutableListOf<ConversationParticipantCrossRef>()
		insertedUsers.forEach {
			relations.add(
				ConversationParticipantCrossRef(insertedConv, it)
			)
		}
		updateUserConversation(relations)
	}

	// Get user dms with friend
	@Transaction
	@Query("""
			SELECT COUNT(*) FROM (
                SELECT friend.* FROM ConversationParticipantCrossRef active
				-- active - activeUser's relation table
                JOIN UserInfo u ON active.userId = u.userId
                JOIN Conversation activeConversations ON active.conversationId = activeConversations.conversationId
				-- friend - friend's relation table
                JOIN ConversationParticipantCrossRef friend ON activeConversations.conversationId = friend.conversationId
                WHERE active.userId = :activeUser AND activeConversations.type = 'DIRECT' AND friend.userId = :friend
			)
	""")
	abstract fun directMessageExists(activeUser: Long, friend: Long): Boolean

	@Transaction
	@Insert
	open fun newDirectMessage(user1: UserInfo, user2: UserInfo): Result<Unit> {
		try {
			if (user1.userId == null || user2.userId == null) {
				throw DirectMessageExceptions.NonExistentUser()
			} else if (user1.userId == user2.userId) {
				throw DirectMessageExceptions.SameSenderAndReceiver()
			} else if (directMessageExists(user1.userId, user2.userId)) {
				throw DirectMessageExceptions.ConversationExists()
			}

			val checkedUsers = mutableListOf<Long>()
			val insertedConv = newConversation(
				Conversation(type = ConversationType.DIRECT)
			)

			// Check if each user exists.
			// TODO: Might be better if I throw if user doesn't exist.
			listOf(user1, user2).forEach { u ->
				if (!(u.userId != null && userExists(u.userId))) {
					checkedUsers.add(newUserInfo(u))
				} else {
					checkedUsers.add(u.userId)
				}
			}

			// Update participants (user-conversation)
			val relations = mutableListOf<ConversationParticipantCrossRef>()
			checkedUsers.forEach {
				relations.add(
					ConversationParticipantCrossRef(insertedConv, it)
				)
			}
			updateUserConversation(relations)
			return Result.success(Unit)
		} catch (e: Exception) {
			return Result.failure(e)
		}
	}

	@Insert
	abstract fun newUserInfo(userInfo: UserInfo): Long

	@Insert(onConflict = OnConflictStrategy.ABORT)
	abstract fun newUserInfo(userInfo: List<UserInfo>): List<Long>

	@Query("SELECT EXISTS(SELECT * FROM UserInfo WHERE userId = :userId)")
	abstract fun userExists(userId: Long): Boolean


	@Insert
	abstract fun newConversation(conversation: Conversation): Long

	@Insert
	abstract fun updateUserConversation(c: List<ConversationParticipantCrossRef>)

	@Insert
	abstract fun updateUserConversation(c: ConversationParticipantCrossRef): Long

}

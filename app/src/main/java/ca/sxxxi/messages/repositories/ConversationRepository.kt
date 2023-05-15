package ca.sxxxi.messages.repositories

import ca.sxxxi.messages.constants.ConversationType
import ca.sxxxi.messages.exceptions.DirectMessageExceptions
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.ConversationParticipantCrossRef
import ca.sxxxi.messages.room.entities.UserInfo
import javax.inject.Inject

class ConversationRepository @Inject constructor(
    private val conversationDao: ConversationDao
) {
    fun newDirectMessage(user1: UserInfo, user2: UserInfo): Result<Unit> {
        try {
            if (user1.userId == null || user2.userId == null) {
                throw DirectMessageExceptions.NonExistentUser()
            } else if (user1.userId == user2.userId) {
                throw DirectMessageExceptions.SameSenderAndReceiver()
            } else if (conversationDao.directMessageExists(user1.userId, user2.userId)) {
                throw DirectMessageExceptions.ConversationExists()
            }

            val checkedUsers = mutableListOf<Long>()
            val insertedConv = conversationDao.newConversation(
                Conversation(type = ConversationType.DIRECT)
            )

            // Check if each user exists.
            // TODO: Might be better if I throw if user doesn't exist.
            listOf(user1, user2).forEach { u ->
                if (!(u.userId != null && conversationDao.userExists(u.userId))) {
                    checkedUsers.add(conversationDao.newUserInfo(u))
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
            conversationDao.updateUserConversation(relations)
            return Result.success(Unit)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    fun newGroupChat(groupName: String? = null, participants: Set<UserInfo>) {
        val insertedConv = conversationDao.newConversation(
            Conversation(type = ConversationType.GROUP, title = groupName)
        )
        val insertedUsers = mutableListOf<Long>()

        // Make sure participants exist
        participants.forEach { u ->
            // If userId is null or user doesn't exist
            if (!(u.userId != null && conversationDao.userExists(u.userId))) {
                insertedUsers.add(conversationDao.newUserInfo(u))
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
        conversationDao.updateUserConversation(relations)
    }
}
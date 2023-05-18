package ca.sxxxi.messages.repository

import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.entities.Message
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ConversationRepository @Inject constructor(
	private val conversationDao: ConversationDao
) {
	suspend fun sendMessage(message: Message) = withContext(Dispatchers.IO) {
		conversationDao.insertMessage(message)
		// TODO: implement Event system alerting receivers of new messages.
	}

}
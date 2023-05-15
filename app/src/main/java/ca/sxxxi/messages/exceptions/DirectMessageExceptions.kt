package ca.sxxxi.messages.exceptions

sealed interface DirectMessageExceptions {
	class NonExistentUser: Exception("User doesn't exist")
	class ConversationExists: Exception("DM duplicate must not exist")
	class SameSenderAndReceiver: Exception("Conversation participants must be unique")
}
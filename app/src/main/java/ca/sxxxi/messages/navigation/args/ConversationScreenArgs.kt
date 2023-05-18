package ca.sxxxi.messages.navigation.args

import androidx.lifecycle.SavedStateHandle

const val conversationIdArgName = "conversationId"

internal class ConversationScreenArgs(
	val conversationId: Long
) {
	constructor(savedStateHandle: SavedStateHandle) : this(
		conversationId = checkNotNull<Long>(savedStateHandle[conversationIdArgName])
	)
}

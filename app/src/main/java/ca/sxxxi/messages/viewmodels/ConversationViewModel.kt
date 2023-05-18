package ca.sxxxi.messages.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ca.sxxxi.messages.navigation.args.ConversationScreenArgs
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.entities.Message
import ca.sxxxi.messages.tools.SessionCache
import ca.sxxxi.messages.viewmodels.uistate.ConversationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConversationViewModel @Inject constructor (
	savedStateHandle: SavedStateHandle,
	private val conversationDao: ConversationDao,
	sessionCache: SessionCache
): ViewModel() {
	private val arguments = ConversationScreenArgs(savedStateHandle)
	var uiState by mutableStateOf(
		ConversationUiState( message = mutableStateOf(
			Message(
				author = sessionCache.getSession()?.activeUser?.userId ?: 1,
				conversationId = arguments.conversationId
			)).value
		)
	)

	fun sendMessage() {
		viewModelScope.launch {
			conversationDao.insertMessage(uiState.message)
		}
	}

}

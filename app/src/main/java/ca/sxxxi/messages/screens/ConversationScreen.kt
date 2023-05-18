package ca.sxxxi.messages.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ca.sxxxi.messages.viewmodels.uistate.ConversationUiState

@Composable
fun ConversationScreen(
	modifier: Modifier = Modifier,
	uiState: ConversationUiState
) {
	Column {
		Text(text = "Test: \nConversation: ${uiState.message.conversationId}\nSession: ${uiState.message.author}")
		MessageList()
		InputSection()
	}
}

@Composable
private fun MessageList() {}

@Composable
private fun InputSection() {

}
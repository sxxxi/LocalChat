package ca.sxxxi.messages.navigation

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import ca.sxxxi.messages.screens.ConversationListScreen
import ca.sxxxi.messages.viewmodels.ConversationListViewModel

const val ConversationListRoute = "conversationList"
//const val ConversationListArgs = "conversation"

fun NavGraphBuilder.conversationListScreen() {
	composable(ConversationListRoute) {
		ConversationListScreen()
	}
}
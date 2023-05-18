package ca.sxxxi.messages.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import ca.sxxxi.messages.constants.Screen
import ca.sxxxi.messages.screens.ConversationListScreen

fun NavGraphBuilder.conversationListScreen(
	onNavigateToConversation: (Long) -> Unit
) {
	composable(Screen.ConversationList.route) {
		ConversationListScreen(onNavigateToConversation = onNavigateToConversation)
	}
}
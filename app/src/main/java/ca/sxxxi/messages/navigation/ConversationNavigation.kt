package ca.sxxxi.messages.navigation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavArgument
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ca.sxxxi.messages.constants.Screen
import ca.sxxxi.messages.screens.ConversationScreen
import ca.sxxxi.messages.viewmodels.ConversationViewModel


fun NavGraphBuilder.conversationScreen() {
	composable(
		route = Screen.Conversation.routeWithArgs,
		arguments = Screen.Conversation.arguments
	) {
		val viewModel: ConversationViewModel = hiltViewModel()
		val uiState = viewModel.uiState
		ConversationScreen(uiState = uiState)
	}
}

fun NavController.navigateToConversation(conversationId: Long) {
	navigate("${Screen.Conversation.route}/$conversationId")
}
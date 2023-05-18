package ca.sxxxi.messages.constants

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument
import ca.sxxxi.messages.navigation.args.conversationIdArgName

sealed class Screen(
	val route: String,
	val routeWithArgs: String = route,
	val arguments: List<NamedNavArgument> = listOf()
) {
	object ConversationList: Screen(
		route ="conversationList",
	)
	object Conversation: Screen(
		route ="conversation",
		routeWithArgs = "conversation/{$conversationIdArgName}",
		arguments = listOf(
			navArgument(conversationIdArgName) { type = NavType.LongType }
		)
)


}
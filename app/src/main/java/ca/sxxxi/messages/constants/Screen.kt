package ca.sxxxi.messages.constants

sealed class Screen(val route: String) {
	object MessageList: Screen("messages/{messages}")
	object MessageItem: Screen("message/{message}")


}
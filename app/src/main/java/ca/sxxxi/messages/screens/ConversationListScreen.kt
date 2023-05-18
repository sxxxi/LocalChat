package ca.sxxxi.messages.screens

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import ca.sxxxi.messages.constants.ConversationType
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.UserInfo
import ca.sxxxi.messages.room.relations.ConversationWithParticipants
import ca.sxxxi.messages.room.relations.UserWithConversations
import ca.sxxxi.messages.ui.theme.MessagesTheme
import ca.sxxxi.messages.viewmodels.ConversationListViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun ConversationListScreen(
	modifier: Modifier = Modifier,
	conversationListViewModel: ConversationListViewModel = hiltViewModel(),
	onNavigateToConversation: (conversationId: Long) -> Unit
) {
	conversationListViewModel.userConversations?.let {
		ConversationListAdapter(
			modifier = modifier.fillMaxSize(),
			userConversations = it,
			onItemClick = onNavigateToConversation
		)
	} ?: {
		// TODO: Display error message
	}
}

@Composable
fun ConversationListAdapter(
	modifier: Modifier = Modifier,
	userConversations: UserWithConversations,
	onItemClick: (Long) -> Unit
) {
	LazyColumn {
		items(userConversations.conversations) {
			ConversationListItem(
				modifier = modifier,
				conversation = it,
				activeUser = userConversations.user,
				onClick = onItemClick
			)
		}
	}
}

@Composable
fun ConversationListItem(
	modifier: Modifier = Modifier,
	activeUser: UserInfo,
	conversation: ConversationWithParticipants,
	onClick: (Long) -> Unit
) {
	Surface(
		modifier = modifier
			.clickable {
				onClick(conversation.conversation.conversationId!!) // TODO: Revise db entry id generation method.
			},
		shape = RoundedCornerShape(5.dp),
		shadowElevation = 4.dp
	) {
		Row(
			horizontalArrangement = Arrangement.SpaceBetween,
			modifier = modifier.padding(25.dp)
		) {
			// Image
			Text(text = "Image")

			// Sender and short preview
			Column(
				modifier = modifier
					.weight(1F)
					.padding(horizontal = 8.dp)
			) {
				ConversationTitle(
					activeUser = activeUser,
					convWithUsers = conversation,
					title = conversation.conversation.title
				)
			}

			// Date time
			Text(
				text = LocalDateTime
					.parse(conversation.conversation.dateCreated)
					.toLocalTime()
					.format(DateTimeFormatter.ofPattern("HH:mm"))
			)
		}
	}
}

@Composable
fun ConversationTitle(
	maxLines: Int = 1,
	activeUser: UserInfo,
	convWithUsers: ConversationWithParticipants,
	title: String?
) {
	var titleUiState by remember { mutableStateOf("") }
	LaunchedEffect(key1 = title) {
		val tem = convWithUsers.conversation.title
		if (tem != null) {
			titleUiState = tem
			return@LaunchedEffect
		}

		val conversation = convWithUsers.conversation
		val participants = convWithUsers.participants

		when (conversation.type) {
			ConversationType.DIRECT -> {
				val friend = participants.last { user ->
					user.userId != activeUser.userId
				}
				titleUiState = "${friend.firstName} ${friend.lastName}"
			}

			ConversationType.GROUP -> {
				val sb = StringBuilder()
				participants.forEachIndexed { i, p ->
					val name = if (p.userId == activeUser.userId) {
						"You"
					} else {
						"${p.firstName} ${p.lastName}"
					}

					val separator = if (i + 1 == participants.lastIndex) {
						", and "
					} else if (i + 1 < participants.lastIndex) {
						", "
					} else ""

					sb.append(name, separator)
				}
				titleUiState = sb.toString()
			}
		}

	}

	Text(text = titleUiState, maxLines = maxLines)
}

@Preview
@Composable
fun ConversationItemPreview() {

}
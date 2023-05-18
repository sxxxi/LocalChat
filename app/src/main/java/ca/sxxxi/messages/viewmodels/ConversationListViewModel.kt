package ca.sxxxi.messages.viewmodels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.entities.UserInfo
import ca.sxxxi.messages.room.relations.UserWithConversations
import ca.sxxxi.messages.tools.Session
import ca.sxxxi.messages.tools.SessionCache
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.Exception
import javax.inject.Inject
import kotlin.reflect.typeOf

@HiltViewModel
class ConversationListViewModel @Inject constructor(
	private val dao: ConversationDao,
	private val sessionCache: SessionCache
): ViewModel() {
	var userConversations: UserWithConversations? by mutableStateOf(null)
		private set
	init {
		viewModelScope.launch {
			val users = listOf<UserInfo>(
				UserInfo(
					userId = 1,
					firstName = "Ken",
					lastName = "Kaneki"
				),
				UserInfo(
					userId = 2,
					firstName = "Iro",
					lastName = "Hasu"
				),
				UserInfo(
					userId = 3,
					firstName = "Shiba",
					lastName = "Inu"
				),
				UserInfo(
					userId = 4,
					firstName = "Foo",
					lastName = "Bar"
				),
				UserInfo(
					userId = 5,
					firstName = "O",
					lastName = "Namae"
				),
				UserInfo(
					userId = 6,
					firstName = "Seiji",
					lastName = "Akakabe"
				)
			)
			sessionCache.clearSession()

			if (sessionCache.getSession() == null) {
				sessionCache.saveSession(session = Session(
					activeUser = users[3]
				))
			}

			val activeUser = sessionCache.getSession()?.activeUser

			withContext(Dispatchers.IO) {
				Log.d("FOO", activeUser.toString())
				val loggedUserId = activeUser?.userId ?: 1

//				// DM with friend
				dao.newDirectMessage(activeUser!!, users.last()).onFailure {
					// Do something on the ui
					Log.d("FOO", it.toString())
				}
//				// Named Group
//				dao.newGroupChat(groupName = "The Boys", participants = users.toSet())
//				// Unnamed group
//				dao.newGroupChat(participants = users.toSet())


//				dao.newConversation(users.subList(0, 1))
//				dao.newConversation(users.subList(0, 2))
//				dao.newConversation(users.subList(0, 5))

				dao.getUserConversationsByUid(loggedUserId).collectLatest {
					// Format displayed title

					userConversations = it
				}
			}
		}
	}
}
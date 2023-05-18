package ca.sxxxi.messages.tools;

import ca.sxxxi.messages.room.entities.UserInfo
import java.io.Serializable

data class Session (
	val activeUser: UserInfo
): Serializable

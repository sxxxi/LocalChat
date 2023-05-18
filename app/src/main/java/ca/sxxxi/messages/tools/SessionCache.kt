package ca.sxxxi.messages.tools

import ca.sxxxi.messages.room.entities.UserInfo

interface SessionCache {
	fun saveSession(session: Session)
	fun getSession(): Session?
	fun clearSession()
}
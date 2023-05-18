package ca.sxxxi.messages.tools

import android.content.SharedPreferences
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import javax.inject.Inject

class SessionCacheImpl @Inject constructor(
	private val sharedPreferences: SharedPreferences
): SessionCache {
	companion object {
		const val SESSION_PREF_KEY = "activeSession"
	}
	private val adapter: JsonAdapter<Session> = Moshi.Builder()
		.add(KotlinJsonAdapterFactory())
		.build()
		.adapter(Session::class.java)

	override fun saveSession(session: Session) {
		sharedPreferences.edit()
			.putString(SESSION_PREF_KEY, adapter.toJson(session))
			.apply()
	}

	override fun getSession(): Session? {
		val sessionString = sharedPreferences.getString(SESSION_PREF_KEY, "")
		if (sessionString.isNullOrEmpty()) return null
		return adapter.fromJson(sessionString)
	}

	override fun clearSession() {
		sharedPreferences.edit().remove(SESSION_PREF_KEY).apply()
	}
}
package ca.sxxxi.messages.di

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import ca.sxxxi.messages.repository.ConversationRepository
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.db.ConversationDb
import ca.sxxxi.messages.tools.SessionCache
import ca.sxxxi.messages.tools.SessionCacheImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ActivityContext
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ConversationModule {
	@Provides
	@Singleton
	fun conversationRepository(
		conversationDao: ConversationDao
	): ConversationRepository {
		return ConversationRepository(conversationDao = conversationDao)
	}

	@Provides
	@Singleton
	fun conversationListDao(
		@ApplicationContext appContext: Context
	): ConversationDao {
		return ConversationDb.dao(appContext)
	}

	@Provides
	@Singleton
	fun sharedPreferences(@ApplicationContext context: Context): SharedPreferences {
		return context.getSharedPreferences("PREFERENCES", Context.MODE_PRIVATE)
	}

	@Provides
	@Singleton
	fun sessionCache(sharedPreferences: SharedPreferences): SessionCache {
		return SessionCacheImpl(sharedPreferences)
	}
}
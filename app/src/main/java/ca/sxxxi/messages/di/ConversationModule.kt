package ca.sxxxi.messages.di

import android.content.Context
import ca.sxxxi.messages.repositories.ConversationRepository
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.db.ConversationDb
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ConversationModule {

	@Provides
	@Singleton
	fun conversationListDao(
		@ApplicationContext appContext: Context
	): ConversationDao {
		return ConversationDb.dao(appContext)
	}

	@Provides
	@Singleton
	fun conversationRepository(
		conversationDao: ConversationDao
	): ConversationRepository {
		return ConversationRepository(conversationDao)
	}
}
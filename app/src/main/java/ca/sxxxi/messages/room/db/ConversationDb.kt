package ca.sxxxi.messages.room.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.entities.Conversation
import ca.sxxxi.messages.room.entities.ConversationParticipantCrossRef
import ca.sxxxi.messages.room.entities.Message
import ca.sxxxi.messages.room.entities.UserInfo

@Database(
	entities = [UserInfo::class,
		Message::class,
		Conversation::class,
		ConversationParticipantCrossRef::class],
	version = 1
)
abstract class ConversationDb: RoomDatabase() {
	abstract fun conversationDao(): ConversationDao

	companion object {
		fun dao(context: Context): ConversationDao {
			return Room.databaseBuilder(
				context = context,
				klass = ConversationDb::class.java,
				name = "ConversationsDb"
			).build().conversationDao()
		}
	}
}
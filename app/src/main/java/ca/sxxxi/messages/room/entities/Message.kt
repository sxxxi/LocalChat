package ca.sxxxi.messages.room.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.io.Serializable
import java.time.LocalDateTime

@Entity(foreignKeys = [ForeignKey(
	entity = Conversation::class,
	parentColumns = ["conversationId"],
	childColumns = ["conversationId"],
	onDelete = ForeignKey.CASCADE
)])
data class Message(
	@PrimaryKey(autoGenerate = true) val messageId: Long? = null,
	val author: Long,
	val conversationId: Long,
	val dateTimeSent: String = LocalDateTime.now().toString(),
	val content: String = "",
): Serializable
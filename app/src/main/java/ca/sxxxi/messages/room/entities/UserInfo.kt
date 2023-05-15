package ca.sxxxi.messages.room.entities

import android.graphics.Bitmap
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class UserInfo(
	@PrimaryKey(autoGenerate = true) val userId: Long? = null,
	val firstName: String,
	val lastName: String,
)
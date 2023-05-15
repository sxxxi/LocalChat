package ca.sxxxi.messages

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import ca.sxxxi.messages.exceptions.DirectMessageExceptions
import ca.sxxxi.messages.repositories.ConversationRepository
import ca.sxxxi.messages.room.dao.ConversationDao
import ca.sxxxi.messages.room.db.ConversationDb
import ca.sxxxi.messages.room.entities.UserInfo
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import javax.inject.Inject

@RunWith(AndroidJUnit4::class)
class ConversationRepositoryTest() {
    private lateinit var conversationRepository: ConversationRepository
    private lateinit var conversationDao: ConversationDao
    private lateinit var conversationDb: ConversationDb
    private lateinit var testUsers: List<Long>

    @Before
    fun createDao() {
        ApplicationProvider.getApplicationContext<android.content.Context>().let {
            conversationDb = Room.databaseBuilder(
                context = it,
                ConversationDb::class.java,
                "TestDB"
            ).build()
            conversationDao = conversationDb.conversationDao()
        }

        conversationRepository = ConversationRepository(conversationDao)

        // Populate UserInfo table for testing
        testUsers = conversationDao.newUserInfo(listOf(
            UserInfo(
                firstName = "Test",
                lastName = "1"
            ),
            UserInfo(
                firstName = "Test",
                lastName = "2"
            )
        ))
    }

    /**
     * UserInfo.userId == null -> User doesn't exist
     */
    @Test
    @Throws(DirectMessageExceptions.NonExistentUser::class)
    fun tryCreateDmWithNonExistentUser() {
        val u1 = UserInfo(
            firstName = "Non",
            lastName = "Existent"
        )
        val u2 = UserInfo(
            firstName = "Non",
            lastName = "Existent"
        )

    }


    /**
     * Test if DM creation throws ConversationExists exception
     * when we try to create a duplicate
     */
    @Test
    @Throws(DirectMessageExceptions.ConversationExists::class)
    fun tryCreateDuplicateDm() {
        val users = mutableListOf<UserInfo>()
        testUsers.forEach {
            conversationDao.getUserById(it)?.let { u ->
                users.add(u)
            }
        }
        if (users.size >= 2) {
            conversationRepository.newDirectMessage(users[0], users[1])
            conversationRepository.newDirectMessage(users[1], users[0])
        }
    }

    @Test
    @Throws(DirectMessageExceptions.SameSenderAndReceiver::class)
    fun tryCreateDmWithSameUser() {
        val users = mutableListOf<UserInfo>()
        testUsers.forEach {
            conversationDao.getUserById(it)?.let { u ->
                users.add(u)
            }
        }
        if (users.size >= 2) {
            conversationRepository.newDirectMessage(users[0], users[0])
        }
    }

}
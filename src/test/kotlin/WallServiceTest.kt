import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WallServiceTest {

    @BeforeEach
    fun clearBeforeTest() {
        WallService.clear()
    }


    @Test
    fun testAdd_postIdNotZero() {
        val post = Post(
            id = 0,
            ownerId = 1,
            text = null,                   // было "Тест добавления поста"
            markedAsAds = null,           // было false
            isPinned = false,
            isFavorite = false,
            canEdit = true,
            canDelete = true,
            likes = null,                 // было Likes()
            comments = null,               // было Comments()
            reposts = Reposts(),
            postType = "post"
        )

        val result = WallService.add(post)
        assertEquals(1, result?.id)
    }

    @Test
    fun testUpdate_existingPost_returnsTrue() {
        val original = Post(
            id = 0,
            ownerId = 1,
            text = "Исходный текст",
            markedAsAds = false,
            isPinned = false,
            isFavorite = false,
            canEdit = true,
            canDelete = true,
            likes = Likes(),
            comments = Comments(),
            reposts = Reposts(),
            postType = "post"
        )
        val saved = WallService.add(original)

        val update = Post(
            id = saved?.id ?: 0,
            ownerId = 1,
            text = null,                     // обновляем на null
            markedAsAds = true,
            isPinned = true,
            isFavorite = false,
            canEdit = false,
            canDelete = false,
            likes = null,                  // обновляем на null
            comments = null,
            reposts = Reposts(count = 3, userReposted = false),
            postType = "repost"
        )

        val result = WallService.update(update)
        assertTrue(result)
    }


    @Test
    fun testUpdate_nonExistingPost_returnsFalse() {
        val fakePost = Post(
            id = 999,
            ownerId = 1,
            text = null,
            markedAsAds = null,
            isPinned = false,
            isFavorite = false,
            canEdit = true,
            canDelete = true,
            likes = null,
            comments = null,
            reposts = Reposts(),
            postType = "post"
        )

        val result = WallService.update(fakePost)
        assertFalse(result)
    }

}

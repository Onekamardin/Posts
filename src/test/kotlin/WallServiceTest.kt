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
            text = "Тест добавления поста",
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
            text = "Обновлённый текст",
            markedAsAds = true,
            isPinned = true,
            isFavorite = false,
            canEdit = false,
            canDelete = false,
            likes = Likes(count = 10, userLikes = true),
            comments = Comments(count = 5, canPost = true, groupsCanPost = false),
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
            text = "Не существующий пост",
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

        val result = WallService.update(fakePost)
        assertFalse(result)
    }
}

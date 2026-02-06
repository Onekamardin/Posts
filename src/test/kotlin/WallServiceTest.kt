import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WallServiceTest {

    @BeforeEach
    fun clearBeforeTest() {
        WallService.clear()

        @Test
        fun testAdd_postIdNotZero() {
            val post = Post(
                id = 0,
                ownerId = 1,
                text = "Тест добавления",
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
            val originalPost = Post(
                id = 0,
                ownerId = 1,
                text = "Старый текст",
            )
            val addedPost = WallService.add(originalPost)

            val updatedPost = Post(
                id = addedPost?.id ?: 0,
                ownerId = 1,
                text = "Новый текст",
            )
            val result = WallService.update(updatedPost)
            assertTrue(result)
        }

        @Test
        fun testUpdateNonExistingPostReturnsFalse() {
            val fakePost = Post(
                id = 999,
                ownerId = 1,
                text = "Не существующий пост",
            )
            val result = WallService.update(fakePost)
            assertFalse(result)
        }
    }
}

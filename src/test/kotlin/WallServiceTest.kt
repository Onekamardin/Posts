import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WallServiceTest {


    @BeforeEach
    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun testCreateComment_success() {
        val post = Post(
            id = 0,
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
            postType = "post",
            attachments = null
        )
        val addedPost = WallService.add(post)

        val comment = Comment(
            id = 0,
            postId = addedPost?.id ?: 0,
            fromId = 100,
            text = "Отличный пост!",
            date = System.currentTimeMillis()
        )

        val result = WallService.createComment(addedPost?.id ?: 0, comment)

        assertEquals(1, result.id)
        assertEquals("Отличный пост!", result.text)
        assertEquals(addedPost?.id, result.postId)
    }

    @Test
    fun testCreateComment_postNotFound() {
        val comment = Comment(
            id = 0,
            postId = 999,
            fromId = 100,
            text = "Комментарий к несуществующему посту",
            date = System.currentTimeMillis()
        )

        assertThrows<PostNotFoundException> {
            WallService.createComment(999, comment)
        }
    }

    @Test
    fun testAdd_postIdNotZero() {
        val post = Post(
            id = 0,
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
            postType = "post",
            attachments = null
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
            postType = "post",
            attachments = null
        )
        val saved = WallService.add(original)

        val update = Post(
            id = saved?.id ?: 0,
            ownerId = 1,
            text = null,
            markedAsAds = true,
            isPinned = true,
            isFavorite = false,
            canEdit = false,
            canDelete = false,
            likes = null,
            comments = null,
            reposts = Reposts(count = 3, userReposted = false),
            postType = "repost",
            attachments = null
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
            postType = "post",
            attachments = null
        )

        val result = WallService.update(fakePost)
        assertFalse(result)
    }

}

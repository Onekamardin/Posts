data class Post(
    var id: Int,
    val ownerId: Int,
    val text: String?,
    val markedAsAds: Boolean?,
    val isPinned: Boolean,
    val isFavorite: Boolean,
    val canEdit: Boolean,
    val canDelete: Boolean,
    val likes: Likes?,
    val comments: Comments?,
    val reposts: Reposts,
    val postType: String,
    val attachments: Array<Attachment>? = null,
)


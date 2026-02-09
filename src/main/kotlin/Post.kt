data class Post(
    var id: Int,
    val ownerId: Int,
    val text: String?,           // nullable
    val markedAsAds: Boolean?,     // nullable
    val isPinned: Boolean,
    val isFavorite: Boolean,
    val canEdit: Boolean,
    val canDelete: Boolean,
    val likes: Likes?,              // nullable
    val comments: Comments?,         // nullable
    val reposts: Reposts,
    val postType: String
)

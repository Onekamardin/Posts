data class Post(
    val id: Int,
    var ownerId: Int = 0,
    var fromId: Int = 0,
    var date: Long = 0L,
    var text: String = "",
    var markedAsAds: Boolean = false,
    var isPinned: Boolean = false,
    var isFavorite: Boolean = false,
    var canEdit: Boolean = false,
    var canDelete: Boolean = false,
    var likes: Likes = Likes(),
    var comments: Comments = Comments(),
    var reposts: Reposts = Reposts(),
    var postType: String = "post"
)

data class Likes(
    var count: Int = 0,
    var userLikes: Boolean = false
)

data class Comments(
    var count: Int = 0,
    var canPost: Boolean = false,
    var groupsCanPost: Boolean = false
)

data class Reposts(
    var count: Int = 0,
    var userReposted: Boolean = false
)

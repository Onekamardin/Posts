data class Photo(
    val id: Int,
    val ownerId: Int,
    val photo130: String,
    val photo604: String
)

data class Video(
    val id: Int,
    val ownerId: Int,
    val title: String,
    val duration: Int // в секундах
)

data class Audio(
    val id: Int,
    val ownerId: Int,
    val artist: String,
    val title: String,
    val duration: Int
)

data class Document(
    val id: Int,
    val title: String,
    val size: Long,
    val url: String
)

data class Link(
    val url: String,
    val title: String?,
    val description: String?
)

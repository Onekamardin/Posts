sealed interface Attachment {
    val type: String
}

data class PhotoAttachment(
    override val type: String = "photo",
    val photo: Photo
) : Attachment

data class VideoAttachment(
    override val type: String = "video",
    val video: Video
) : Attachment

data class AudioAttachment(
    override val type: String = "audio",
    val audio: Audio
) : Attachment

data class DocumentAttachment(
    override val type: String = "doc",
    val document: Document
) : Attachment

data class LinkAttachment(
    override val type: String = "link",
    val link: Link
) : Attachment

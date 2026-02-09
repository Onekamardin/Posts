fun main() {
    val photo = Photo(1, 100, "https://vk.com/photo130", "https://vk.com/photo604")
    val video = Video(2, 100, "Весёлое видео", 120)

    val photoAttachment = PhotoAttachment(photo = photo)
    val videoAttachment = VideoAttachment(video = video)

    val post = Post(
        id = 0,
        ownerId = 100,
        text = "Пост с фото и видео!",
        markedAsAds = null,
        isPinned = false,
        isFavorite = false,
        canEdit = true,
        canDelete = true,
        likes = null,
        comments = null,
        reposts = Reposts(),
        postType = "post",
        attachments = arrayOf(photoAttachment, videoAttachment)
    )

    val addedPost = WallService.add(post)
    println("Пост добавлен с ID: ${addedPost?.id}")

    val retrievedPost = WallService.getById(addedPost?.id ?: 0)
    retrievedPost?.attachments?.forEach { attachment ->
        when (attachment) {
            is PhotoAttachment -> println("Фото: ${attachment.photo.photo604}")
            is VideoAttachment -> println("Видео: ${attachment.video.title}")
            else -> println("Другое вложение: ${attachment.type}")
        }
    }
}

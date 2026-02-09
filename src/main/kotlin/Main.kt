fun main() {
    val post1 = Post(
        id = 0,
        ownerId = 123,
        text = "Привет, мир!",
        markedAsAds = false,
        isPinned = false,
        isFavorite = false,
        canEdit = true,
        canDelete = true,
        likes = Likes(count = 42, userLikes = true),
        comments = Comments(count = 15, canPost = true, groupsCanPost = false),
        reposts = Reposts(count = 5, userReposted = false),
        postType = "post")
    val savedPost1 = WallService.add(post1)
    println("Добавлен пост: $savedPost1")

    val post2 = Post(id = 0,
        ownerId = 456,
        text = null,  // текст отсутствует
        markedAsAds = null,  // не указано, реклама ли это
        isPinned = true,
        isFavorite = true,
        canEdit = false,
        canDelete = false,
        likes = null,  // лайки не указаны
        comments = null,  // комментарии не указаны
        reposts = Reposts(),  // пустые репосты
        postType = "story")
    val savedPost2 = WallService.add(post2)
    println("Добавлен пост: $savedPost2")

    val updatedPost = savedPost1?.copy(text = "Обновлённый текст!")
    val isUpdated = WallService.update(updatedPost!!)
    println("Пост обновлён: $isUpdated")


}

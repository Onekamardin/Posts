fun main() {
    val post1 = Post(id = 0, ownerId = 1, text = "Привет!")
    val savedPost1 = WallService.add(post1)
    println("Добавлен пост: $savedPost1")

    val post2 = Post(id = 0, ownerId = 2, text = "Второй пост!")
    val savedPost2 = WallService.add(post2)
    println("Добавлен пост: $savedPost2")

    val updatedPost = savedPost1?.copy(text = "Обновлённый текст!")
    val isUpdated = WallService.update(updatedPost!!)
    println("Пост обновлён: $isUpdated")


}

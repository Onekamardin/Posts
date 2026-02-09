object WallService {
    private var posts = emptyArray<Post>()
    private var nextId = 1


    fun add(post: Post): Post? {
        val newPost = post.copy(id = nextId)
        posts = posts.plus(newPost)
        nextId++
        return newPost
    }


    fun update(post: Post): Boolean {
        for (i in posts.indices) {
            if (posts[i].id == post.id) {
                posts[i] = post
                return true
            }
        }
        return false
    }

    fun clear() {
        posts = emptyArray()
        nextId = 1
    }



    fun getById(id: Int): Post? = posts.find { it.id == id }
}

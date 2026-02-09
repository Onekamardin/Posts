object WallService {
    private var posts = emptyArray<Post>()
    private var nextId = 1
    private var nextCommentId = 1
    private var comments = emptyArray<Comment>()


    fun createComment(postId: Int, comment: Comment): Comment {
        val post = posts.find { it.id == postId }

        if (post == null) {
            throw PostNotFoundException(postId)
        }

        val newComment = comment.copy(id = nextCommentId)
        comments = comments.plus(newComment)
        nextCommentId++

        return newComment
    }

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

package mx.edu.utng.mrg.basedatos2.data.repository

import kotlinx.coroutines.flow.Flow
import mx.edu.utng.mrg.basedatos2.data.local.dao.PostDao
import mx.edu.utng.mrg.basedatos2.data.local.entity.Post

class PostRepository(private val postDao: PostDao) {
    //Lista de publicaciones
    val posts: Flow<List<Post>> = postDao.getAll()

    suspend fun insert(post: Post) {
        postDao.insert(post)
    }

    suspend fun delete(post: Post) {
        postDao.delete(post)
    }

    suspend fun update(post: Post) {
        postDao.update(post)
    }

    suspend fun deleteAll() {
        postDao.deleteAll()
    }

    suspend fun getPostById(postId: Int): Flow<Post?> {
        return postDao.getPostById(postId = postId)
    }
}
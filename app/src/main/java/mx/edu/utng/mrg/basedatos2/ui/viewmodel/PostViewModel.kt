package mx.edu.utng.mrg.basedatos2.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mx.edu.utng.mrg.basedatos2.data.local.entity.Post
import mx.edu.utng.mrg.basedatos2.data.repository.PostRepository

class PostViewModel(private val repository: PostRepository): ViewModel() {
    //Devuelve todas las publicaciones
    val posts: StateFlow<List<Post>> =
        repository.posts.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    //Agregar publicacion
    fun addPost(content: String) {
        viewModelScope.launch {
            val post = Post(content = content)
            repository.insert(post)
        }
    }

    //Borrar post
    fun deletePost(post: Post) {
        viewModelScope.launch {
            repository.delete(post)
        }
    }

    //Actualizar post
    fun updatePost(content: String) {
        viewModelScope.launch {
            val post = Post(content = content)
            repository.update(post)
        }
    }

    //Borrar todas las publicaciones
    fun deleteAllPost() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }

    //Obtener un elemento en especifico
    fun getPostById(id: Int): Flow<Post?> {
        return repository.getPostById(id)
    }
}
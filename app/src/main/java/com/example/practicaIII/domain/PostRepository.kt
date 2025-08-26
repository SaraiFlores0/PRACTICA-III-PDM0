package com.example.practicaIII.domain

import com.example.practicaIII.data.model.Post
import com.example.practicaIII.data.remote.RetrofitInstance

class PostRepository {
    private val api = RetrofitInstance.api

    suspend fun fetchPosts(): List<Post> {
        return api.getPosts().take(5)
    }
}
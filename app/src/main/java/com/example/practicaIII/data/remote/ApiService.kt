package com.example.practicaIII.data.remote

import com.example.practicaIII.data.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}


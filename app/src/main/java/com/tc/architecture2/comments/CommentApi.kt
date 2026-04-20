package com.tc.architecture2.comments

import retrofit2.http.GET

interface CommentApi {
    @GET("comments")
    suspend fun getComments(): List<CommentsItem>
}

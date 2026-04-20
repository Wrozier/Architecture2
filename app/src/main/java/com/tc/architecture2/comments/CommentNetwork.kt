package com.tc.architecture2.comments

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object CommentNetwork {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val commentApi: CommentApi = retrofit.create(CommentApi::class.java)

}

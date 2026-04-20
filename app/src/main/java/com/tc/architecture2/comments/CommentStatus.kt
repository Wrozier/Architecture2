package com.tc.architecture2.comments

import com.google.gson.annotations.SerializedName
import org.w3c.dom.Comment

class CommentStatus (

    @SerializedName("status")
    val status: String,
    @SerializedName("data")
    val data: List<Comment>,
    @SerializedName("message")
    val message: String
)

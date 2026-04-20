package com.tc.architecture2.comments

class CommentRepository(private val commentApi: CommentApi ) {

    suspend fun getComments() : List<CommentsItem> {
        return commentApi.getComments()
    }
}

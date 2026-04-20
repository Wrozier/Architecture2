package com.tc.architecture2.comments

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CommentList(modifier: Modifier = Modifier,
                comments: List<CommentsItem>){

    LazyColumn(modifier.fillMaxSize()) {
        items(comments){ comm ->
            CommentListItem(comment = comm )
        }
    }
}

@Composable
fun CommentListItem(modifier: Modifier = Modifier, comment: CommentsItem){
    Card(modifier.fillMaxWidth().padding(8.dp)){
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text("ID: ${comment.id}")
            Text("Name: ${comment.name}")
            Text("Email: ${comment.email}")
            Text("Body: ${comment.body}")
        }
    }
}

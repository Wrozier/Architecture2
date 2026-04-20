package com.tc.architecture2.comments

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class CommentActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val commentViewModel by viewModels<CommentViewModel>(
                factoryProducer = {
                    object : ViewModelProvider.Factory {
                        @Suppress("UNCHECKED_CAST")
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            if (modelClass.isAssignableFrom(CommentViewModel::class.java)) {
                                return CommentViewModel(
                                    repository = CommentRepository(CommentNetwork.commentApi)
                                ) as T
                            }
                            throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
                        }
                    }
                }
            )

            val comments by commentViewModel.comments.collectAsStateWithLifecycle()
            val isLoading by commentViewModel.isLoading.collectAsStateWithLifecycle()

            LaunchedEffect(Unit) {
                commentViewModel.loadComment()
            }

            CommentScreen(
                modifier = Modifier.fillMaxWidth(),
                comments = comments,
                isLoading = isLoading,
                loadData = { commentViewModel.loadComment() }
            )
        }
    }
}

package com.tc.architecture2.comments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CommentViewModel(
    private val repository: CommentRepository
) : ViewModel() {

    private val _comments = MutableStateFlow<List<CommentsItem>>(emptyList())
    val comments = _comments.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    init {
        loadComment()
    }

    fun loadComment() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val result = repository.getComments()
                _comments.value = result
                println(" Loaded ${result.size} comments successfully")
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Unknown error"
                e.printStackTrace()
                println(" API Error: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
    }
}
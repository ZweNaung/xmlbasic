package com.example.day02

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    private val _post = MutableLiveData<Post>()
    val post : LiveData<Post> get() = _post

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> get() = _error


    fun fetchPost(){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getPostById(1)
                _post.value = response
            }catch (e: Exception){
                _error.value = e.message ?: "အမှားအယွင်းတစ်ခု ဖြစ်ပွားခဲ့ပါသည်"
            }
        }
    }
}
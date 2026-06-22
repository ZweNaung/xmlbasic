package com.example.day02

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _counter = MutableLiveData(0)


    val counter: LiveData<Int> get() = _counter

    fun incrementCounter(){
        _counter.value = (_counter.value ?: 0) +1
    }
    fun decrementCounter(){
        val currentValue = _counter.value ?: 0

        _counter.value = (currentValue -1).coerceAtLeast(0)
    }
}
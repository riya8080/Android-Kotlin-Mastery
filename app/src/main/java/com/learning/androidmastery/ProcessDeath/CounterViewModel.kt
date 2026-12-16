package com.learning.androidmastery.ProcessDeath

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class CounterViewModel(
    private val savedStateHandle: SavedStateHandle
): ViewModel()
{
    var count: Int
        get() = savedStateHandle["count"] ?: 0
        set(value){
            savedStateHandle["count"] = value
        }

    fun increment(){
        count++
    }
}
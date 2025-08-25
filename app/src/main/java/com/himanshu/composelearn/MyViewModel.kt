package com.himanshu.composelearn

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyViewModel(val savedStateHandle: SavedStateHandle) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()


    init {
//        loadData()
    }


     fun loadData(){
        viewModelScope.launch {
            _isLoading.value = true
            delay(3000)
            _isLoading.value = false
        }
    }








//    var counter : MutableState<Int> = mutableIntStateOf(0)
//    val text : MutableState<String> = mutableStateOf("")
//
//    fun onUserInputChanged(newInput: String) {
//        savedStateHandle["input"] = newInput  // Save to savedStateHandle
//        text.value = newInput
//    }
//
//
//    init {
//        val data = savedStateHandle.getLiveData<String>("input").value ?:"null"
//        Log.i(this.javaClass.name,data)
//    }
}
package com.example.yapracticumsprint27cohort23.screens.third

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ThirdScreenViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val superArgumentString: String? = savedStateHandle["superArgument"]

    private var param = ""

    fun setParam(it: String) {
        param = "I'm saved from $it $superArgumentString"
    }

    fun logParam() {
        Log.e("Я ПРИШЕЛ", param)
    }
}
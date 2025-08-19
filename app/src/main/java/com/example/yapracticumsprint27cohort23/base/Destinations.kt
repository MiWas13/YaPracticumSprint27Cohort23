package com.example.yapracticumsprint27cohort23.base

import kotlinx.serialization.Serializable

@Serializable
data class BaseThird(
    val superArgument: String
)

@Serializable
data class ThirdScreen(
    val superArgument: String
)

@Serializable
data object ThirdScreen2
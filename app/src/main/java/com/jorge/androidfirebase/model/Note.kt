package com.jorge.androidfirebase.model

data class Note(
    var id: String? = null,
    var userId: String = "",
    val title: String = "",
    val content: String = ""
)
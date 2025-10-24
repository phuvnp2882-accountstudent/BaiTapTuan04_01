package com.example.baitaptuan04_01.data

data class Book(
    val id: Int,
    val title: String,
    var isBorrowed: Boolean = false
)

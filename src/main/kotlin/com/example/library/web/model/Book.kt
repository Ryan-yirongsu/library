package com.example.library.web.model

data class Book (
    var id: Int,
    var isbn: String,
    var title: String,
    var author: String,
    var publicationyear: Int,
    var publisher: String,
    var available: Boolean = true
)
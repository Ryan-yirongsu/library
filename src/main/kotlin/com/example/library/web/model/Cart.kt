package com.example.library.web.model

import java.io.Serializable

data class Cart (
    val book: Book,
    var quantity: Int = 1
): Serializable


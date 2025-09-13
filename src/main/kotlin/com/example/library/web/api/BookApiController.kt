package com.example.library.web.api

import com.example.library.service.BookService
import jakarta.websocket.server.PathParam
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/books")
class BookApiController(private val bookService: BookService) {

    @GetMapping
    fun getBooks() = bookService.getAllBooks()

    @GetMapping("/{id}")
    fun getBookById(@PathVariable(value = "id") id:Int) = bookService.getBook(id)
}
package com.example.library.web.controller

import com.example.library.data.entity.BookEntity
import org.springframework.ui.Model
import com.example.library.service.BookService
import com.example.library.service.CartService
import org.springframework.stereotype.Controller
import org.springframework.ui.set
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
@RequestMapping("/book")
class BookController(
    private val bookService: BookService,
    private val cartService: CartService
) {

    //@GetMapping
 /*   fun getAllBooks(model: Model): String {

        model["books"]=bookService.getAllBooks()
        model["activePage"]="book"
        return "book_page"
    }*/

    @GetMapping
   fun searchBooks(
        @RequestParam(value = "title", required = false, defaultValue = "") searchTerm: String,
        model: Model): String {
        model["books"]=bookService.searchBooks(searchTerm)
        model["searchTerm"]=searchTerm
        model["cartCount"] = cartService.getTotalItems()
        model["activePage"]="book"
        return "book_page"
    }
}
package com.example.library.service

import com.example.library.web.model.Book
import com.example.library.web.model.Cart
import org.springframework.dao.DuplicateKeyException
import org.springframework.stereotype.Component
import org.springframework.web.context.annotation.SessionScope
import java.io.Serializable

@Component
@SessionScope
class CartService: Serializable {
    private val carts: MutableList<Cart> = mutableListOf()
    val items : List<Cart> get() = carts.toList()

    fun addBook(book: Book) = when(carts.find{book.id==it.book.id}) {
        null -> carts.add(Cart(book = book))
        else -> throw DuplicateKeyException("${book.title} already exists in the cart")
    }

    fun getTotalItems() : Int = carts.size

    fun clearCart() = carts.clear()

    fun removeItem(id:Int) = carts.removeIf{it.book.id==id}
}
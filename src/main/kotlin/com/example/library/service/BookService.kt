package com.example.library.service

import com.example.library.data.entity.BookEntity
import com.example.library.data.repository.BookRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class BookService(private val bookRepository: BookRepository) {
    fun getAllBooks() = bookRepository.findAll().map { it.toBook() }.take(20)

    fun searchBooks(searchTerm: String) =
        bookRepository.findBySearchTerm(searchTerm)
            .map {
                it.toBook().copy(
                    title = highLightTerm(it.title, searchTerm),
                    author = highLightTerm(it.author, searchTerm),
                    publisher = highLightTerm(it.publisher, searchTerm),
                )
            }.take(20)

    fun highLightTerm(text: String, searchTerm:String):String {

        val regex = Regex(Regex.escape(searchTerm), RegexOption.IGNORE_CASE)
        return text.replace(regex){"<span style='color:red;'>${it.value}</span>"}
    }
    fun getBook(id:Int) = bookRepository.findById(id.toLong())
        .map{it.toBook()}.orElseThrow { RuntimeException("Book $id not found!") }
}
package com.example.library.data.repository

import com.example.library.data.entity.BookEntity
import com.example.library.data.entity.CategoryEntity
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.assertNotNull
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import kotlin.test.Test
import kotlin.test.assertFalse

@DataJpaTest
class BookRepositoryTest {
    @Autowired
    lateinit var bookRepository: BookRepository

    val book1 = BookEntity(title="Chinese", author = "Zhan")
    val book2 = BookEntity(title = "English", author = "Huang")

    @Test
    fun contextLoads(){
        assertNotNull(bookRepository)
    }

    @Test
    fun testFindAllCategories(){
        bookRepository.save(book1)
        bookRepository.save(book2)

        val allBooks = bookRepository.findAll()
        assertNotNull(allBooks)
        assertEquals(allBooks.size, 2)
        assertTrue(allBooks.contains(book1))
        assertTrue(allBooks.contains(book2))
    }

    @Test
    fun testDeleteCategory(){
        val saved = bookRepository.save(book1)
        assertTrue(bookRepository.existsById(saved.id.toLong()))

        bookRepository.deleteById(saved.id.toLong())
        assertFalse(bookRepository.existsById(saved.id.toLong()))
    }


}
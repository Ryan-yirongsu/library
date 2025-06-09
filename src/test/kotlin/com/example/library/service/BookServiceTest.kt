package com.example.library.service

import com.example.library.data.entity.BookEntity
import com.example.library.data.entity.CategoryEntity
import com.example.library.data.repository.BookRepository
import com.example.library.data.repository.CategoryRepository
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@ExtendWith(MockitoExtension::class)
class BookServiceTest {
    @Mock
    private lateinit var bookRepository: BookRepository

    @InjectMocks
    private lateinit var bookService: BookService

    @Test
    fun `should get all books in service`() {
        //arrange
        val bookEntities = listOf(
            BookEntity(title="Chinese", author = "Zhan"),
            BookEntity(title = "English", author = "Huang")
        )

        whenever(bookRepository.findAll()).thenReturn(bookEntities)

        //act
        val result = bookService.getAllBooks()
        //assert
        assertNotNull(result)
        assertEquals(bookEntities.size, result.size)

        verify(bookRepository, times(1)).findAll()
    }
}
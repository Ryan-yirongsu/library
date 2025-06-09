package com.example.library.web.controller
import com.example.library.service.BookService
import com.example.library.service.CategoryService
import com.example.library.web.model.Book
import com.example.library.web.model.Category
import org.hamcrest.Matchers.containsString
import org.hamcrest.Matchers.hasSize
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.model
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.view
import kotlin.test.Test

@WebMvcTest(controllers = [BookController::class])
class BookControllerTest {
    @MockitoBean
    private lateinit var bookService: BookService

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun testGetAll() {
        val book = listOf(
            Book(1,"Huang","Huang","Huang",19,"Huang",true),
            Book(2,"Huan","Huan","Huan",19,"Huang",true),
            Book(3,"Hu","Hu","Hu",19,"Huang",true)
        )
        whenever(bookService.getAllBooks()).thenReturn(book)

        mockMvc.perform(get("/book"))
            .andExpect(status().isOk)
            .andExpect(view().name("book_page"))
            .andExpect(model().attribute("books", hasSize<Book>(3)))
            .andExpect(content().string(containsString("Huang")))
    }
}
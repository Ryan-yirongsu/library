package com.example.library.web.controller

import com.example.library.service.CategoryService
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
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.model
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.view
import kotlin.test.Test

@WebMvcTest(controllers = [CategoryController::class])
class CategoryControllerTest {
    @MockitoBean
    private lateinit var categoryService: CategoryService

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun testGetAll() {
        val category = listOf(
            Category(1, "Chinese", "Huang"),
            Category(2, "English", "Mang"),
            Category(3, "Music", "Mung")
        )
        whenever(categoryService.getAllCategories()).thenReturn(category)

        mockMvc.perform(get("/category"))
            .andExpect(status().isOk)
            .andExpect(view().name("category_page"))
            .andExpect(model().attribute("categories", hasSize<Category>(3)))
            .andExpect(content().string(containsString("Chinese")))
    }
}
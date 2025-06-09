package com.example.library.service

import com.example.library.data.entity.CategoryEntity
import com.example.library.data.repository.CategoryRepository
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.aot.hint.TypeReference.listOf
import kotlin.test.Test
import org.mockito.kotlin.*
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@ExtendWith(MockitoExtension::class)
class CategoryServiceTest {
    @Mock
    private lateinit var categoryRepository: CategoryRepository

    @InjectMocks
    private lateinit var categoryService: CategoryService

    @Test
    fun `should get all categories in service`() {
        //arrange
        val categoryEntities = listOf(
            CategoryEntity(categoryname="Chinese", description = "Zhan"),
            CategoryEntity(categoryname="English", description = "Huang")
        )

        whenever(categoryRepository.findAll()).thenReturn(categoryEntities)

        //act
        val result = categoryService.getAllCategories()
        //assert
        assertNotNull(result)
        assertEquals(categoryEntities.size, result.size)

        verify(categoryRepository, times(1)).findAll()
    }
}
package com.example.library.data.repository

import com.example.library.data.entity.CategoryEntity
import com.example.library.web.model.Category
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.assertNotNull
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import kotlin.test.Test
import kotlin.test.assertFalse

@DataJpaTest
class CategoryRepositoryTest {
    @Autowired
    lateinit var categoryRepository: CategoryRepository

    val category1 = CategoryEntity(categoryname="Chinese", description = "Zhan")
    val category2 = CategoryEntity(categoryname="English", description = "Huang")

    @Test
    fun contextLoads(){
        assertNotNull(categoryRepository)
    }

    @Test
    fun testFindAllCategories(){
        categoryRepository.save(category1)
        categoryRepository.save(category2)

        val allCategories = categoryRepository.findAll()
        assertNotNull(allCategories)
        assertEquals(allCategories.size, 2)
        assertTrue(allCategories.contains(category1))
        assertTrue(allCategories.contains(category2))
    }

    @Test
    fun testDeleteCategory(){
        val saved = categoryRepository.save(category1)
        assertTrue(categoryRepository.existsById(saved.id.toLong()))

        categoryRepository.deleteById(saved.id.toLong())
        assertFalse(categoryRepository.existsById(saved.id.toLong()))
    }


}
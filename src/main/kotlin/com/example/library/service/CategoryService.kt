package com.example.library.service

import com.example.library.data.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(private val categoryRepository: CategoryRepository) {
    fun getAllCategories() =
        categoryRepository.findAll().map { it.toCategory() }
}
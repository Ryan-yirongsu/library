package com.example.library.web.controller

import com.example.library.service.CategoryService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/category")
class CategoryController (private val categoryService: CategoryService) {
    @GetMapping
    fun getAllCategories(model: Model): String {

        model["categories"]=categoryService.getAllCategories()
        model["activePage"]="category"
        return "category_page"
    }
}
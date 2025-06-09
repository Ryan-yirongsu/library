package com.example.library.service

import com.example.library.data.entity.BookEntity
import com.example.library.data.entity.CategoryEntity
import com.example.library.data.entity.CourseEntity
import com.example.library.data.entity.StudentEntity
import com.example.library.web.model.Book
import com.example.library.web.model.Category
import com.example.library.web.model.Course
import com.example.library.web.model.Student

fun CategoryEntity.toCategory() = Category(
    this.id,
    this.categoryname,
    this.description
)

fun BookEntity.toBook() = Book(
    id = this.id,
    isbn = this.isbn,
    title = this.title,
    author = this.author,
    publicationyear = this.publicationyear,
    publisher = this.publisher,
    available = this.availablecopies > 1
)

fun StudentEntity.toStudent() = Student(
    id = this.id,
    name = this.name,
    gender = this.gender,
    age = this.age,
)

fun Student.toStudentEntity() = StudentEntity(
    id = this.id,
    name = this.name,
    gender = this.gender,
    age = this.age,
)

fun CourseEntity.toCourse() = Course(
    id = this.id,
    name = this.name,
    teacher = this.teacher
)

fun Course.toCourseEntity() = CourseEntity(
    id = this.id,
    name = this.name,
    teacher = this.teacher
)
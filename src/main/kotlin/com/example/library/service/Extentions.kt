package com.example.library.service

import com.example.library.data.entity.BookEntity
import com.example.library.data.entity.CategoryEntity
import com.example.library.data.entity.CourseEntity
import com.example.library.data.entity.LoanEntity
import com.example.library.data.entity.StudentEntity
import com.example.library.data.entity.UserEntity
import com.example.library.web.model.Book
import com.example.library.web.model.Category
import com.example.library.web.model.Course
import com.example.library.web.model.Loan
import com.example.library.web.model.Student
import com.example.library.web.model.User
import org.springframework.security.crypto.bcrypt.BCrypt
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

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

fun UserEntity.toUser() = User(
    id = this.id,
    username = this.username,
    password = this.password,
    firstname = this.firstname,
    lastname = this.lastname,
    email = this.email,
)

fun User.toUserEntity() = UserEntity(
    username = this.username,
    password = BCryptPasswordEncoder().encode(this.password),
    firstname = this.firstname,
    lastname = this.lastname,
    email = this.email,
)

fun LoanEntity.toLoan() = Loan(
    id = this.id,
    book = this.book.toBook(),
    borrowdate = this.borrowdate,
    duedate = this.duedate,
    returndate = this.returndate,
    status = this.status
)

fun Book.toBookEntity() = BookEntity(
    id = this.id,
    isbn = this.isbn,
    title = this.title,
    author = this.author,
    publisher = this.publisher,
    publicationyear = this.publicationyear
)
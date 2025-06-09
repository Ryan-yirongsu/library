package com.example.library.data.repository

import com.example.library.data.entity.BookEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface BookRepository: JpaRepository<BookEntity, Long> {

    @Query("select b from BookEntity b where b.title ilike %:searchTerm% or b.author ilike %:searchTerm% or b.publisher ilike %:searchTerm%")
    fun findBySearchTerm(searchTerm: String): List<BookEntity>
}
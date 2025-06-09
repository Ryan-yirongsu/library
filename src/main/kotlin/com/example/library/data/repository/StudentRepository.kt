package com.example.library.data.repository

import com.example.library.data.entity.StudentEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface StudentRepository: JpaRepository<StudentEntity, Long> {
    @Query("select s from StudentEntity s where s.name ilike %:searchTerm%")
    fun findBySearchTerm(searchTerm: String): List<StudentEntity>
}
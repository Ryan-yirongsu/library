package com.example.library.data.repository

import com.example.library.data.entity.LoanEntity
import com.example.library.data.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface LoanRepository : JpaRepository<LoanEntity, Long> {
    fun findByUser(user: UserEntity): List<LoanEntity>
}
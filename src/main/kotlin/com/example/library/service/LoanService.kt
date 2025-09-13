package com.example.library.service

import com.example.library.data.entity.LoanEntity
import com.example.library.data.entity.LoanStatus
import com.example.library.data.repository.LoanRepository
import com.example.library.data.repository.UserRepository
import com.example.library.web.model.Cart
import com.example.library.web.model.Loan
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.temporal.ChronoUnit

@Service
class LoanService(
   private val loanRepository: LoanRepository,
   private val userRepository: UserRepository,
) {

    @Transactional
    fun getAllLoans(userId: Int): List<Loan>{
        val user = userRepository.findById(userId.toLong()).orElse(null)

        return loanRepository.findByUser(user).map{ it.toLoan() }
    }

    @Transactional
    fun borrowBooks(userId: Int,carts: List<Cart>): Result<Unit>{
        val defaultLoanDays = 14L
        val borrowDate = LocalDate.now()
        val dueDate = borrowDate.plus(defaultLoanDays, ChronoUnit.DAYS)

        return runCatching {val user = userRepository.findById(userId.toLong())
        .orElse(null)

        carts.forEach {
            loanRepository.save(
                LoanEntity(
                    book = it.book.toBookEntity(),
                    user = user,
                    borrowdate = borrowDate,
                    duedate = dueDate,
                    returndate = null,
                    status = LoanStatus.Borrowed,
                )
            )
        }
            Unit
        }

    }
}
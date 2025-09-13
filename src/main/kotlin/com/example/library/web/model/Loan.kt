package com.example.library.web.model

import com.example.library.data.entity.LoanStatus
import java.time.LocalDate

data class Loan(
    var id:Int,
    var book:Book,
    var borrowdate: LocalDate,
    var duedate: LocalDate,
    var returndate:LocalDate?=null,
    var status: LoanStatus,
)
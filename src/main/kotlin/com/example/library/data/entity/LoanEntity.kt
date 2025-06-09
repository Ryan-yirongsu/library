package com.example.library.data.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.time.LocalDate

@Entity
@Table(name = "loans")
open class LoanEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loanid", nullable = false)
    open var id: Int = 0

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bookid", nullable = false)
    open var bookid: BookEntity? = null

    @ColumnDefault("CURRENT_DATE")
    @Convert(disableConversion = true)
    @Column(name = "borrowdate", nullable = false)
    open var borrowdate: LocalDate? = null

    @Convert(disableConversion = true)
    @Column(name = "duedate", nullable = false)
    open var duedate: LocalDate? = null

    @Convert(disableConversion = true)
    @Column(name = "returndate")
    open var returndate: LocalDate? = null

    @Column(name = "loanstatus", nullable = false, length = 20)
    open var loanstatus: String = "default"
}
package com.example.library.data.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault

@Entity
@Table(name = "books")
open class BookEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bookid", nullable = false)
    open var id: Int = 0,

    @Column(name = "isbn", nullable = false, length = 20)
    open var isbn: String = "Default",

    @Column(name = "title", nullable = false)
    open var title: String = "Default",

    @Column(name = "author", nullable = false)
    open var author: String = "Default",

    @Column(name = "publicationyear")
    open var publicationyear: Int = 0,

    @Column(name = "publisher")
    open var publisher: String = "Default",

    @ColumnDefault("1")
    @Column(name = "totalcopies", nullable = false)
    open var totalcopies: Int = 0,

    @ColumnDefault("1")
    @Column(name = "availablecopies", nullable = false)
    open var availablecopies: Int = 0
)
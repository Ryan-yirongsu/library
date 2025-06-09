package com.example.library.data.entity

import jakarta.persistence.*

@Entity
@Table(name = "categories")
open class CategoryEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categoryid", nullable = false)
    open var id: Int = 0,

    @Column(name = "categoryname", nullable = false)
    open var categoryname: String ="default" ,

    @Column(name = "description", length = Integer.MAX_VALUE)
    open var description: String = "default"
)
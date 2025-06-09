package com.example.library.data.entity

import jakarta.persistence.*

@Entity
@Table(name = "student")
open class StudentEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    open var id: Int = 0,

    @Column(name = "name")
    open var name: String = "default",

    @Column(name = "gender", length = 10)
    open var gender: String = "default",

    @Column(name = "age")
    open var age: Int = 0
)
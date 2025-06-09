package com.example.library.data.entity

import jakarta.persistence.*

@Entity
@Table(name = "course")
open class CourseEntity(id: Int, name: String, teacher: String) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    open var id: Int = 0

    @Column(name = "name")
    open var name: String = "default"

    @Column(name = "teacher")
    open var teacher: String = "default"
}
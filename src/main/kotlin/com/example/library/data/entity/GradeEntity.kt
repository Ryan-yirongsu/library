package com.example.library.data.entity

import jakarta.persistence.*

@Entity
@Table(name = "grade")
open class GradeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    open var id: Int = 0

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    open var student: StudentEntity? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    open var course: CourseEntity? = null

    @Column(name = "score")
    open var score: Int = 0
}
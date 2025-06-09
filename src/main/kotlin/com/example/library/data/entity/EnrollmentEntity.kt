package com.example.library.data.entity

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "enrollment")
open class EnrollmentEntity {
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

    @Column(name = "enroll_date")
    open var enrollDate: LocalDate? = null
}
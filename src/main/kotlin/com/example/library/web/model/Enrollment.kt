package com.example.library.web.model

import com.example.library.data.entity.CourseEntity
import com.example.library.data.entity.StudentEntity
import java.time.LocalDate

data class Enrollment (
    var id: Int,
    var student: StudentEntity,
    var course: CourseEntity,
    var enrollDate: LocalDate
)

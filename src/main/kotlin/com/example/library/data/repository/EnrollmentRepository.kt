package com.example.library.data.repository

import com.example.library.data.entity.CourseEntity
import com.example.library.data.entity.EnrollmentEntity
import com.example.library.web.model.Enrollment

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface EnrollmentRepository: JpaRepository<EnrollmentEntity, Long>{
    fun findByCourseId(courseId:Long):List<Enrollment>
    fun findByStudentId(studentId:Long):List<Enrollment>
}
package com.example.library.service

import com.example.library.data.repository.CourseRepository
import com.example.library.data.repository.EnrollmentRepository
import com.example.library.web.model.Course
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service

@Service
class CourseService(
    private val courseRepository: CourseRepository,
    private val enrollmentRepository: EnrollmentRepository)
{
    fun getAllCourses() = courseRepository.findAll().map { it.toCourse() }
    fun addCourse(course: Course) = courseRepository
        .save(course.toCourseEntity()).toCourse()

    fun editCourse(id: Int) = courseRepository
        .findById(id.toLong()).orElse(null).toCourse()

    fun updateCourse(course: Course) = courseRepository
        .save(course.toCourseEntity()).toCourse()

    fun deleteCourse(id: Int) = courseRepository
        .deleteById(id.toLong())
    fun findBycourseId(id: Long) = courseRepository.findById(id).orElse(null)

    fun getEnrollments(courseId:Long) = enrollmentRepository.findByCourseId(courseId)

    fun getStudentEnrollments(studentId:Long) = enrollmentRepository.findByStudentId(studentId)

    fun getCoursePage(page:Int,size:Int) =
        courseRepository.findAll(PageRequest.of(page, size))
        .map { it.toCourse() }
}
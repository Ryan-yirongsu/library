package com.example.library.service

import com.example.library.data.entity.StudentEntity
import com.example.library.data.repository.StudentRepository
import com.example.library.web.model.Student
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service

@Service
class StudentService(private val studentRepository: StudentRepository) {
    fun getAllStudents() = studentRepository.findAll().map { it.toStudent() }
    fun addStudent(student: Student): Student {
        return studentRepository.save(student.toStudentEntity()).toStudent()
    }

    fun findStudent(id: Int): Student {
        return studentRepository.findById(id.toLong()).orElse(null).toStudent()
    }

    fun updateStudent(student: Student) {
        studentRepository.save(student.toStudentEntity()).toStudent()
    }

    fun deleteStudent(id: Int) {
        studentRepository.deleteById(id.toLong())
    }

    fun getStudentPage(page: Int, size: Int) = studentRepository.findAll(PageRequest.of(page, size))
        .map { it.toStudent() }

    fun searchStudents(searchTerm: String) =
        studentRepository.findBySearchTerm(searchTerm)
            .map {
                it.toStudent()
                    .copy(name = highLightTerm(it.name, searchTerm))
            }

    fun highLightTerm(text: String, searchTerm: String): String {
        val regex = Regex(Regex.escape(searchTerm), RegexOption.IGNORE_CASE)
        return text.replace(regex) { "<span style='color:red;'>${it.value}</span>" }
    }
}
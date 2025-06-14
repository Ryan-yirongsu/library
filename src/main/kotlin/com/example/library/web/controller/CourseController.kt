package com.example.library.web.controller

import com.example.library.data.entity.CourseEntity
import com.example.library.data.repository.CourseRepository
import com.example.library.service.CourseService
import com.example.library.service.StudentService
import com.example.library.service.toCourse
import com.example.library.service.toStudent
import com.example.library.web.model.Course
import com.example.library.web.model.Enrollment
import com.example.library.web.model.Student
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
class CourseController(
    private val courseService: CourseService,
    private val studentService: StudentService,
) {
    @GetMapping("/course")
    fun getAllCourse(model: Model,
                     @RequestParam(defaultValue = "0") page:Int,
                     @RequestParam(defaultValue = "2") size:Int): String {
        var courses: Page<Course> = courseService.getCoursePage(page,size)
        model["coursePage"] = courses
        model["currentPage"] = page
        model["PageSize"] = size
        model["activePage"]="course"
        return "course_page"
    }

    @GetMapping("/course/add")
    fun AddCourse(model: Model): String {
        model["courses"] = Course()
        return "course_add"
    }

    @PostMapping("/course/add")
    fun SaveCourse(@ModelAttribute course: Course, model: Model): String {
        model["courses"] = courseService.addCourse(course)
        model["message"] = "course added successfully"
        return "redirect:/course"
    }

    @GetMapping("/course/edit/{id}")
    fun EditCourse(@PathVariable("id") id: Int, model: Model): String {
        var course = courseService.editCourse(id)
        model["courses"] = course
        return "course_edit"
    }

    @PostMapping("/course/update")
    fun UpdateCourse(@ModelAttribute course: Course, model: Model): String {
        courseService.updateCourse(course)
        model["message"] = "course updated successfully"
        return "redirect:/course"
    }

    @GetMapping("/course/delete/{id}")
    fun DeleteCourse(@PathVariable("id") id: Int, model: Model): String {
        try {
            courseService.deleteCourse(id)
            model["message"] = "course deleted successfully"
        } catch (e: Exception) {
            model["message"] = "course not found"
        }
        return "redirect:/course"
    }

    @GetMapping("/enrollment")
    fun ListAllEnrollments(@RequestParam(required = false) courseId: Long, model: Model): String {
        var courses: List<Course> = courseService.getAllCourses()
        model["courses"] = courses
        if (courseId != null) {
            var enrollments: List<Enrollment> = courseService.getEnrollments(courseId)
            var students = mutableListOf<Student>()
            for (enrollment in enrollments) {
                students.add(enrollment.student.toStudent())
            }
            val course = courseService.findBycourseId(courseId)
            model["course"] = course
            model["students"] = students
        }
        return "enrollment"
    }

    @GetMapping("/enrollment/{id}")
    fun ListStudentEnrollment(@PathVariable("id") id: Int, model: Model): String {
        val student = studentService.getAllStudents()
        model["students"] = student
        if(student != null) {
           var enrollments:List<Enrollment> = courseService.getStudentEnrollments(id.toLong())
            var courses = mutableListOf<Course>()
            for (enrollment in enrollments) {
                courses.add(enrollment.course.toCourse())
            }
            model["enrollments"] = enrollments
        }
        return "student_enrollment"
    }
}
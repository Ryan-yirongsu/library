package com.example.library.web.controller

import com.example.library.data.repository.StudentRepository
import com.example.library.service.StudentService
import com.example.library.web.model.Student
import org.springframework.data.domain.Page
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.servlet.mvc.support.RedirectAttributes

@Controller
@RequestMapping("/student")
class StudentController(private val studentService: StudentService, private val studentRepository: StudentRepository) {

//    @GetMapping
//    fun GetAllStudent(
//        model: Model,
//        @RequestParam(defaultValue = "0") page: Int,
//        @RequestParam(defaultValue = "40") size: Int
//    ): String {
//        var students: Page<Student> = studentService.getStudentPage(page, size)
//        model["studentPage"] = students
//        model["currentPage"] = page
//        model["PageSize"] = size
//        return "student_page"
//    }

    @GetMapping
    fun searchStudents(
        @RequestParam(value = "title", required = false, defaultValue = "") searchTerm: String,model: Model
    ):String {
        model["students"] =studentService.searchStudents(searchTerm)
        model["searchTerm"]=searchTerm
        return "student_page"
    }



    @GetMapping("/add")
    fun AddStudent(model: Model): String {
        model["students"] = Student()
        return "student_add"
    }

    @PostMapping("/add")
    fun SaveStudent(@ModelAttribute("student") student: Student,redirectAttributes: RedirectAttributes): String {
        studentService.addStudent(student)
        redirectAttributes.addFlashAttribute("message", "添加学生信息成功")
        return "redirect:/student"
    }

    @GetMapping("/edit/{id}")
    fun EditStudent(@PathVariable("id") id: Int, model: Model): String {
        var student = studentService.findStudent(id)
        model["students"] = student
        return "student_edit"
    }

    @PostMapping("/update")
    fun UpdateStudent(@ModelAttribute ("student") student: Student, redirectAttributes: RedirectAttributes): String {
        studentService.updateStudent(student)
        redirectAttributes.addFlashAttribute("message", "更新学生信息成功")
        return "redirect:/student"
    }

    @GetMapping("/delete/{id}")
    fun DeleteStudent(@PathVariable("id") id: Int, redirectAttributes: RedirectAttributes): String {
        try {
            studentService.deleteStudent(id)
            redirectAttributes.addFlashAttribute("message", "删除学生成功")
        } catch (e: Exception) {
            redirectAttributes.addFlashAttribute("errormessage", "删除学生失败")
        }
        return "redirect:/student"
    }


}
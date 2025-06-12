package com.example.library.web.controller

import com.example.library.service.UserService
import com.example.library.web.model.User
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping

@Controller
class AuthController (private val userService: UserService) {

    @GetMapping("/register")
    fun showRegisterPage(model: Model): String {
        model["user"] = User()
        return "register"
    }

    @PostMapping("/register")
        fun registerUser(@ModelAttribute user:User, model:Model):String{
            userService.registerUser(user)
                .onFailure {
                    model["error"] = it.message
                    model["user"] = user
                    return "register"
                }
                return "redirect:/login?registered"
        }
}
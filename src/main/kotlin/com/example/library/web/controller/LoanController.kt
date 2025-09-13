package com.example.library.web.controller

import com.example.library.data.entity.LoanEntity
import com.example.library.data.repository.LoanRepository
import com.example.library.service.LoanService
import com.example.library.web.model.User
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.RequestMapping


@Controller
@RequestMapping("/loan")
class LoanController (private val loanService: LoanService) {

    @RequestMapping
    fun getLoans(model: Model,@AuthenticationPrincipal user: User): String {
        model["loans"] = loanService.getAllLoans(user.id)
        model["activePage"] = "loan"
        return "loan"
    }
}
package com.example.library.data.entity

import com.example.library.web.model.Cart

enum class LoanStatus(val description:String) {
    Borrowed ("Borrowed"),
    Returned ("Returned"),
    Overdue("Overdue");

    fun isFinished():Boolean{
        return this == Returned
    }

    fun getUserDescription():String{
        return this.description
    }


}
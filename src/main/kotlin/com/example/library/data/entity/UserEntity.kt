package com.example.library.data.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.time.LocalDate

@Entity
@Table(name = "users")
open class UserEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid", nullable = false)
    open var id: Int = 0,

    @Column(name = "username", nullable = false)
     var username: String = "",

    @Column(name = "password", nullable = false)
     var password: String = "",

    @Column(name = "firstname", nullable = false)
     var firstname: String = "",

    @Column(name = "lastname", nullable = false)
     var lastname: String = "",

    @Column(name = "email")
     var email: String = "",

    @Column(name = "phonenumber", length = 20)
    var phonenumber: String = "",

    @ColumnDefault("CURRENT_DATE")
    @Convert(disableConversion = true)
    @Column(name = "registrationdate")
     var registrationdate: LocalDate? = null,

    @Column(name = "address", length = Integer.MAX_VALUE)
    var address: String = ""
)
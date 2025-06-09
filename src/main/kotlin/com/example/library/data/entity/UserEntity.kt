package com.example.library.data.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.time.LocalDate

@Entity
@Table(name = "users")
open class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid", nullable = false)
    open var id: Int = 0

    @Column(name = "username", nullable = false)
    open var username: String = "default"

    @Column(name = "password", nullable = false)
    open var password: String = "default"

    @Column(name = "firstname", nullable = false)
    open var firstname: String = "default"

    @Column(name = "lastname", nullable = false)
    open var lastname: String = "default"

    @Column(name = "email")
    open var email: String = "default"

    @Column(name = "phonenumber", length = 20)
    open var phonenumber: String = "default"

    @ColumnDefault("CURRENT_DATE")
    @Convert(disableConversion = true)
    @Column(name = "registrationdate")
    open var registrationdate: LocalDate? = null

    @Column(name = "address", length = Integer.MAX_VALUE)
    open var address: String = "default"
}
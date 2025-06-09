package com.example.library.data.entity

import jakarta.persistence.*

@Entity
@Table(name = "administrators")
open class AdministratorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "adminid", nullable = false)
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

    @Column(name = "role")
    open var role: String = "default"
}
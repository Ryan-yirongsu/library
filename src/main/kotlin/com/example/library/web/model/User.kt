package com.example.library.web.model

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

data class User(
    var id: Int = 0,
    private var username: String = "",
    private var password: String = "",
    var firstname: String = "",
    var lastname: String = "",
    var email: String = "",
    var phone: String = "",
    var address: String = "",
) : UserDetails {
    override fun getAuthorities(): Collection<GrantedAuthority?>? {
        return mutableListOf(SimpleGrantedAuthority("ROLE_USER"))
    }

    override fun getPassword(): String? {
        return password
    }

    fun setPassword(password: String) {
        this.password = password
    }

    override fun getUsername(): String {
        return username
    }
}
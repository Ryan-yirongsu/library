package com.example.library.service

import com.example.library.data.entity.UserEntity
import com.example.library.data.repository.UserRepository
import com.example.library.web.model.User
import org.springframework.dao.DuplicateKeyException
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository)
    : UserDetailsService {
    override fun loadUserByUsername(username: String): UserDetails =
        userRepository.findByUsername(username)?.toUser()
            ?:throw UsernameNotFoundException("User not found $username")

    fun registerUser(user: User): Result<Unit> =
        when(userRepository.findByUsername(user.username)){
            null -> {
                userRepository.save(user.toUserEntity())
                Result.success(Unit)
            }
            else -> Result.failure(DuplicateKeyException("User already exists ${user.username}"))
        }


}
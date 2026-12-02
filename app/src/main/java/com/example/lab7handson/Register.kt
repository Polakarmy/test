package com.example.lab7handson

class Register (private val userRepository: UserRepository){

    fun validateRegistrationInput(
        username: String,
        password: String,
        confirmedPassword: String
    ): Boolean {
        if (username.isEmpty() || password.isEmpty() || confirmedPassword.isEmpty())
        {
            return false
        }
        if (password != confirmedPassword)
        {
            return false
        }
        if (userRepository.isUserExists(username))
        {
            return false
        }

        if (password.count { it.isDigit() } < 2)
        {
            return false
        }
        return true

    }
}
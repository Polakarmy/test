package com.example.lab7handson

class UserRepository {

    fun isUserExists(username: String): Boolean {
        val existingUsers = listOf("Mohamed", "Ahmed","Omar")
        return username in existingUsers
    }
}
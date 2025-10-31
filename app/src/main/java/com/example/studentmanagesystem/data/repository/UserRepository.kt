package com.example.studentmanagesystem.data.repository

import com.example.studentmanagesystem.data.dao.UserDao
import com.example.studentmanagesystem.data.entity.User

class UserRepository(private val userDao: UserDao) {

    suspend fun insertUser(user: User) = userDao.insertUser(user)

    suspend fun deleteUser(user: User) = userDao.deleteUser(user)

    suspend fun login(username: String, password: String): User? =
        userDao.login(username, password)

    suspend fun getAllUsers() = userDao.getAllUsers()
}

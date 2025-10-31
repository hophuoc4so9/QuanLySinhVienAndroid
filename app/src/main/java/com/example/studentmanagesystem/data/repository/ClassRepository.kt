package com.example.studentmanagesystem.data.repository

import com.example.studentmanagesystem.data.dao.ClassDao
import com.example.studentmanagesystem.data.dao.UserDao
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.data.entity.User

class ClassRepository(private val classDao: ClassDao) {

    suspend fun insert(classroom: Classroom) = classDao.insert(classroom)

    suspend fun delete(classroom: Classroom) = classDao.delete(classroom)

    suspend fun update(classroom: Classroom) = classDao.update(classroom)


    suspend fun getAll() = classDao.getAll()

    suspend fun getClassById(id: Int) = classDao.getClassById(id)
}

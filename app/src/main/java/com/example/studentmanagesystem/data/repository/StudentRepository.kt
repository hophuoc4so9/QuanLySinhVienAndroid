package com.example.studentmanagesystem.data.repository

import com.example.studentmanagesystem.data.dao.StudentDao
import com.example.studentmanagesystem.data.entity.Student


class StudentRepository(private val studentDao: StudentDao) {

    suspend fun insert(sudent: Student) = studentDao.insert(sudent)

    suspend fun delete(sudent: Student) = studentDao.delete(sudent)

    suspend fun update(sudent: Student) = studentDao.update(sudent)


    suspend fun getAll() = studentDao.getAll()

    suspend fun getStudentById(id: Int) = studentDao.getStudentById(id)
}

package com.example.studentmanagesystem.ui.student

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.studentmanagesystem.data.dao.ClassDao
import com.example.studentmanagesystem.data.dao.StudentDao
import com.example.studentmanagesystem.data.database.AppDatabase
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.data.entity.Student
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class StudentManagementViewModel (application: Application) : AndroidViewModel(application) {

    private val studentDao: StudentDao
    val allsv: LiveData<List<Student>>


    init {
        val db = AppDatabase.getDatabase(application)
        studentDao = db.studentDao()
        allsv = studentDao.getAll()

    }
    fun getStudentById(id: Int): LiveData<Student?> {
        return studentDao.getStudentById(id)
    }


    fun insert(student: Student) {
        viewModelScope.launch(Dispatchers.IO) {
            studentDao.insert(student)
        }
    }


    fun update(student: Student) {
        viewModelScope.launch(Dispatchers.IO) {
            studentDao.update(student)
        }
    }
    fun delete(student: Student) {
        viewModelScope.launch(Dispatchers.IO){
            studentDao.delete(student)
        }
    }


}
package com.example.studentmanagesystem.ui.classroom

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.studentmanagesystem.data.dao.ClassDao
import com.example.studentmanagesystem.data.database.AppDatabase
import com.example.studentmanagesystem.data.entity.Classroom
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UpdateClassViewModel (application: Application) : AndroidViewModel(application) {

    private val classDao: ClassDao
    val allLopHoc: LiveData<List<Classroom>>

    init {
        val db = AppDatabase.getDatabase(application)
        classDao = db.classDao()

        allLopHoc = classDao.getAll()

    }
    fun getClassById(id: Int): LiveData<Classroom?> {
        return classDao.getClassById(id)
    }


    fun insert(classroom: Classroom) {
        viewModelScope.launch(Dispatchers.IO) {
            classDao.insert(classroom)
        }
    }


    fun update(classroom: Classroom) {
        viewModelScope.launch(Dispatchers.IO) {
            classDao.update(classroom)
        }
    }

}
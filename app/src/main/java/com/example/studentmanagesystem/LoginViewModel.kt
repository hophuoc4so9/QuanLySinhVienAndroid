package com.example.studentmanagesystem.ui.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.studentmanagesystem.data.dao.UserDao
import com.example.studentmanagesystem.data.database.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao: UserDao

    val loginResult = MutableLiveData<Boolean>()

    init {
        val db = AppDatabase.getDatabase(application)
        userDao = db.userDao()


    }

    fun onLoginClicked(username: String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val user = userDao.login(username, password)
            loginResult.postValue(user != null)
        }
    }
}
package com.example.studentmanagesystem.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.studentmanagesystem.data.dao.ClassDao
import com.example.studentmanagesystem.data.dao.StudentDao
import com.example.studentmanagesystem.data.dao.UserDao
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.data.entity.Student
import com.example.studentmanagesystem.data.entity.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [User::class, Classroom::class, Student::class], exportSchema = false, version = 3)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun classDao(): ClassDao
    abstract fun studentDao(): StudentDao



    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance

                instance.insertAdminIfNeeded(context)

                instance
            }
        }
    }

    private fun insertAdminIfNeeded(context: Context) {
        CoroutineScope(Dispatchers.IO).launch {
            val dao = userDao()
            val users = dao.getAllUsers()
            if (users.isEmpty()) {
                dao.insertUser(User(username = "admin", password = "admin"))
            }
        }
    }
}

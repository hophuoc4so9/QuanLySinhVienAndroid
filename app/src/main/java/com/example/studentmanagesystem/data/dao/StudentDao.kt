package com.example.studentmanagesystem.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.studentmanagesystem.data.entity.Student

@Dao
interface StudentDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(student: Student)

    @Delete
    suspend fun delete(student: Student)
    @Update
    suspend fun update(student: Student)
    @Query("SELECT * FROM student ORDER BY id_student ASC")
    fun getAll(): LiveData<List<Student>>


    @Query("SELECT * FROM student WHERE id_student = :id")
    fun getStudentById(id: Int): LiveData<Student?>
}

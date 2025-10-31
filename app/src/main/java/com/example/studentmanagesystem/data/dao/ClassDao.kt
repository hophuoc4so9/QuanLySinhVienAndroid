package com.example.studentmanagesystem.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.studentmanagesystem.data.entity.Classroom

@Dao
interface ClassDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(Classroom: Classroom)

    @Delete
    suspend fun delete(Classroom: Classroom)
    @Update
    suspend fun update(Classroom: Classroom)
    @Query("SELECT * FROM class ORDER BY id ASC")
    fun getAll(): LiveData<List<Classroom>>


    @Query("SELECT * FROM class WHERE id = :id")
    fun getClassById(id: Int): LiveData<Classroom?>
}

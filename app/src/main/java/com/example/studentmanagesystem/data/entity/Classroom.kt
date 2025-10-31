package com.example.studentmanagesystem.data.entity

import  androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Class")
data class Classroom(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val code_class: String,
    val name_class: String,
    val class_number: Int

)
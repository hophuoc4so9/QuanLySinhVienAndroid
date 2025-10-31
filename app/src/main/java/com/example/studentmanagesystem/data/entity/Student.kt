package com.example.studentmanagesystem.data.entity

import  androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Student")
data class Student(
    @PrimaryKey(autoGenerate = true)
    val id_student: Int = 0,
    var id_class: String,
    var name_class: String,
    var code_student: String,
    var name_student: String,
    var gender_student: String,
    var birthday_student: String,
    var address_student: String,



)
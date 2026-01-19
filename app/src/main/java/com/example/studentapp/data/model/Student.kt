package com.example.studentapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey
    val studentId: String,
    val name: String,
    val email: String,
    val phone: String? = null,
    val department: String? = null,
    val semester: String? = null,
    val password: String
)

package com.example.studentapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "classes")
data class ClassEntity(
    @PrimaryKey
    val classId: String,
    val className: String,
    val subjectName: String,
    val instructorName: String,
    val schedule: String, // e.g., "Monday, 10:00 AM - 11:30 AM"
    val location: String? = null
)

package com.example.studentapp.utils

import android.content.Context
import com.example.studentapp.data.database.AttendanceDatabase
import com.example.studentapp.data.model.ClassEntity
import com.example.studentapp.data.model.Student
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DatabaseInitializer {
    fun initializeDatabase(context: Context) {
        val database = AttendanceDatabase.getDatabase(context)
        val studentDao = database.studentDao()
        val classDao = database.classDao()

        CoroutineScope(Dispatchers.IO).launch {
            // Initialize sample students (using REPLACE strategy to always update)
            val sampleStudent = Student(
                studentId = "STU001",
                name = "Prancy Patel",
                email = "prancy.patel@uvpce.ac.in",
                phone = "+1234567890",
                department = "Computer Engineering",
                semester = "6",
                password = "password123"
            )
            studentDao.insertStudent(sampleStudent)

            // Add another sample student
            val sampleStudent2 = Student(
                studentId = "STU002",
                name = "Jane Smith",
                email = "jane.smith@uvpce.ac.in",
                phone = "+1234567891",
                department = "Electrical Engineering",
                semester = "6",
                password = "password123"
            )
            studentDao.insertStudent(sampleStudent2)

            // Initialize sample classes (using REPLACE strategy to always update)
            val sampleClasses = listOf(
                ClassEntity(
                    classId = "CS101",
                    className = "Introduction to Programming",
                    subjectName = "Computer Engineering",
                    instructorName = "Dr. Smith",
                    schedule = "Monday, Wednesday, Friday - 10:00 AM - 11:00 AM",
                    location = "Room 101, Building A"
                ),
                ClassEntity(
                    classId = "CS201",
                    className = "Data Structures",
                    subjectName = "Computer Engineering",
                    instructorName = "Dr. Johnson",
                    schedule = "Tuesday, Thursday - 2:00 PM - 3:30 PM",
                    location = "Room 202, Building B"
                ),
                ClassEntity(
                    classId = "EE101",
                    className = "Circuit Analysis",
                    subjectName = "Electrical Engineering",
                    instructorName = "Dr. Williams",
                    schedule = "Monday, Wednesday - 1:00 PM - 2:30 PM",
                    location = "Room 301, Building C"
                )
            )
            classDao.insertClasses(sampleClasses)
        }
    }
}


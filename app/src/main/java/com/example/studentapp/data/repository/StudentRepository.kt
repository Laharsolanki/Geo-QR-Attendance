package com.example.studentapp.data.repository

import com.example.studentapp.data.dao.StudentDao
import com.example.studentapp.data.model.Student
import kotlinx.coroutines.flow.Flow

class StudentRepository(private val studentDao: StudentDao) {
    suspend fun getStudentById(studentId: String): Student? = studentDao.getStudentById(studentId)
    
    suspend fun getStudentByEmail(email: String): Student? = studentDao.getStudentByEmail(email)
    
    suspend fun insertStudent(student: Student) = studentDao.insertStudent(student)
    
    suspend fun updateStudent(student: Student) = studentDao.updateStudent(student)
    
    suspend fun deleteStudent(student: Student) = studentDao.deleteStudent(student)
    
    fun getAllStudents(): Flow<List<Student>> = studentDao.getAllStudents()
}

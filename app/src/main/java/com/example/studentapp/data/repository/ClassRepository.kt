package com.example.studentapp.data.repository

import com.example.studentapp.data.dao.ClassDao
import com.example.studentapp.data.model.ClassEntity
import kotlinx.coroutines.flow.Flow

class ClassRepository(private val classDao: ClassDao) {
    fun getAllClasses(): Flow<List<ClassEntity>> = classDao.getAllClasses()
    
    suspend fun getClassById(classId: String): ClassEntity? = classDao.getClassById(classId)
    
    suspend fun insertClass(classEntity: ClassEntity) = classDao.insertClass(classEntity)
    
    suspend fun insertClasses(classes: List<ClassEntity>) = classDao.insertClasses(classes)
    
    suspend fun updateClass(classEntity: ClassEntity) = classDao.updateClass(classEntity)
    
    suspend fun deleteClass(classEntity: ClassEntity) = classDao.deleteClass(classEntity)
}

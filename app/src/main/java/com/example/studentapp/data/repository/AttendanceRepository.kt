package com.example.studentapp.data.repository

import com.example.studentapp.data.dao.AttendanceDao
import com.example.studentapp.data.model.Attendance
import kotlinx.coroutines.flow.Flow

class AttendanceRepository(private val attendanceDao: AttendanceDao) {
    fun getAttendanceByStudentId(studentId: String): Flow<List<Attendance>> =
        attendanceDao.getAttendanceByStudentId(studentId)
    
    fun getAttendanceByStudentAndClass(studentId: String, classId: String): Flow<List<Attendance>> =
        attendanceDao.getAttendanceByStudentAndClass(studentId, classId)
    
    fun getAttendanceByDateRange(studentId: String, startDate: Long, endDate: Long): Flow<List<Attendance>> =
        attendanceDao.getAttendanceByDateRange(studentId, startDate, endDate)
    
    suspend fun getAttendanceById(id: Long): Attendance? = attendanceDao.getAttendanceById(id)
    
    suspend fun insertAttendance(attendance: Attendance) = attendanceDao.insertAttendance(attendance)
    
    suspend fun updateAttendance(attendance: Attendance) = attendanceDao.updateAttendance(attendance)
    
    suspend fun deleteAttendance(attendance: Attendance) = attendanceDao.deleteAttendance(attendance)
    
    suspend fun getPresentCount(studentId: String, classId: String): Int =
        attendanceDao.getPresentCount(studentId, classId)
    
    suspend fun getTotalCount(studentId: String, classId: String): Int =
        attendanceDao.getTotalCount(studentId, classId)
}

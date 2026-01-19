package com.example.studentapp.data.dao

import androidx.room.*
import com.example.studentapp.data.model.Attendance
import kotlinx.coroutines.flow.Flow

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance WHERE studentId = :studentId ORDER BY date DESC")
    fun getAttendanceByStudentId(studentId: String): Flow<List<Attendance>>

    @Query("SELECT * FROM attendance WHERE studentId = :studentId AND classId = :classId ORDER BY date DESC")
    fun getAttendanceByStudentAndClass(studentId: String, classId: String): Flow<List<Attendance>>

    @Query("SELECT * FROM attendance WHERE studentId = :studentId AND date >= :startDate AND date <= :endDate ORDER BY date DESC")
    fun getAttendanceByDateRange(studentId: String, startDate: Long, endDate: Long): Flow<List<Attendance>>

    @Query("SELECT * FROM attendance WHERE id = :id LIMIT 1")
    suspend fun getAttendanceById(id: Long): Attendance?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(attendance: Attendance)

    @Update
    suspend fun updateAttendance(attendance: Attendance)

    @Delete
    suspend fun deleteAttendance(attendance: Attendance)

    @Query("SELECT COUNT(*) FROM attendance WHERE studentId = :studentId AND classId = :classId AND status = 'Present'")
    suspend fun getPresentCount(studentId: String, classId: String): Int

    @Query("SELECT COUNT(*) FROM attendance WHERE studentId = :studentId AND classId = :classId")
    suspend fun getTotalCount(studentId: String, classId: String): Int
}

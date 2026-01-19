package com.example.studentapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.studentapp.data.database.AttendanceDatabase
import com.example.studentapp.data.repository.AttendanceRepository
import com.example.studentapp.data.repository.ClassRepository
import com.example.studentapp.data.repository.StudentRepository

class ViewModelFactory(private val database: AttendanceDatabase) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(StudentRepository(database.studentDao())) as T
        }
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(
                StudentRepository(database.studentDao()),
                ClassRepository(database.classDao()),
                AttendanceRepository(database.attendanceDao())
            ) as T
        }
        if (modelClass.isAssignableFrom(QRScannerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QRScannerViewModel(
                AttendanceRepository(database.attendanceDao()),
                ClassRepository(database.classDao())
            ) as T
        }
        if (modelClass.isAssignableFrom(AttendanceHistoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AttendanceHistoryViewModel(
                AttendanceRepository(database.attendanceDao()),
                ClassRepository(database.classDao())
            ) as T
        }
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProfileViewModel(StudentRepository(database.studentDao())) as T
        }
        if (modelClass.isAssignableFrom(MyAttendanceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MyAttendanceViewModel(
                StudentRepository(database.studentDao()),
                ClassRepository(database.classDao()),
                AttendanceRepository(database.attendanceDao())
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

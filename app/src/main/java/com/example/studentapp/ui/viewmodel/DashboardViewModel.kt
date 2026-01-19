package com.example.studentapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentapp.data.model.Attendance
import com.example.studentapp.data.model.ClassEntity
import com.example.studentapp.data.model.Student
import com.example.studentapp.data.repository.AttendanceRepository
import com.example.studentapp.data.repository.ClassRepository
import com.example.studentapp.data.repository.StudentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

data class DashboardUiState(
    val student: Student? = null,
    val classes: List<ClassEntity> = emptyList(),
    val recentAttendance: List<Attendance> = emptyList(),
    val overallAttendancePercentage: Float = 0f,
    val classesAttended: Int = 0,
    val totalClasses: Int = 0,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class DashboardViewModel(
    private val studentRepository: StudentRepository,
    private val classRepository: ClassRepository,
    private val attendanceRepository: AttendanceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun loadDashboardData(studentId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val student = studentRepository.getStudentById(studentId)
                if (student != null) {
                    combine(
                        classRepository.getAllClasses(),
                        attendanceRepository.getAttendanceByStudentId(studentId)
                    ) { classes, attendance ->
                        // Calculate overall attendance from attendance list
                        val totalClasses = attendance.size
                        val totalPresent = attendance.count { it.status == "Present" }
                        val overallPercentage = if (totalClasses > 0) {
                            (totalPresent.toFloat() / totalClasses.toFloat()) * 100f
                        } else 0f
                        
                        DashboardUiState(
                            student = student,
                            classes = classes,
                            recentAttendance = attendance.take(5),
                            overallAttendancePercentage = overallPercentage,
                            classesAttended = totalPresent,
                            totalClasses = totalClasses,
                            isLoading = false,
                            errorMessage = null
                        )
                    }.collect { state ->
                        _uiState.value = state
                    }
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Student not found"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load data: ${e.message ?: e.toString()}"
                )
            }
        }
    }

    init {
        // Load initial data when ViewModel is created
    }

    suspend fun getAttendancePercentage(classId: String): Float {
        val student = _uiState.value.student ?: return 0f
        val present = attendanceRepository.getPresentCount(student.studentId, classId)
        val total = attendanceRepository.getTotalCount(student.studentId, classId)
        return if (total > 0) {
            (present.toFloat() / total.toFloat()) * 100f
        } else {
            0f
        }
    }
}


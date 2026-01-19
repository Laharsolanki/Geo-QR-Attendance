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
import kotlinx.coroutines.launch
import java.util.*

data class SubjectAttendance(
    val classId: String,
    val className: String,
    val courseCode: String,
    val attended: Int,
    val total: Int,
    val percentage: Float
)

data class MyAttendanceUiState(
    val student: Student? = null,
    val overallPercentage: Float = 0f,
    val classesAttended: Int = 0,
    val totalClasses: Int = 0,
    val classesMissed: Int = 0,
    val subjectAttendance: List<SubjectAttendance> = emptyList(),
    val weeklyAttendance: Map<String, Float> = emptyMap(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class MyAttendanceViewModel(
    private val studentRepository: StudentRepository,
    private val classRepository: ClassRepository,
    private val attendanceRepository: AttendanceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyAttendanceUiState())
    val uiState: StateFlow<MyAttendanceUiState> = _uiState.asStateFlow()

    fun loadAttendanceData(studentId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val student = studentRepository.getStudentById(studentId)
                if (student != null) {
                    combine(
                        classRepository.getAllClasses(),
                        attendanceRepository.getAttendanceByStudentId(studentId)
                    ) { classes, attendance ->
                        // Calculate overall attendance
                        val totalClasses = attendance.size
                        val classesAttended = attendance.count { it.status == "Present" }
                        val classesMissed = totalClasses - classesAttended
                        val overallPercentage = if (totalClasses > 0) {
                            (classesAttended.toFloat() / totalClasses.toFloat()) * 100f
                        } else 0f

                        // Calculate subject-wise attendance
                        val subjectAttendanceList = classes.map { classEntity ->
                            val classAttendance = attendance.filter { it.classId == classEntity.classId }
                            val attended = classAttendance.count { it.status == "Present" }
                            val total = classAttendance.size
                            val percentage = if (total > 0) {
                                (attended.toFloat() / total.toFloat()) * 100f
                            } else 0f
                            
                            SubjectAttendance(
                                classId = classEntity.classId,
                                className = classEntity.className,
                                courseCode = classEntity.classId,
                                attended = attended,
                                total = total,
                                percentage = percentage
                            )
                        }

                        // Calculate weekly attendance (simplified - by day of week)
                        val calendar = Calendar.getInstance()
                        val weeklyMap = mutableMapOf<String, Float>()
                        val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri")
                        
                        dayNames.forEach { day ->
                            // Simplified: calculate average for demo
                            weeklyMap[day] = overallPercentage
                        }

                        MyAttendanceUiState(
                            student = student,
                            overallPercentage = overallPercentage,
                            classesAttended = classesAttended,
                            totalClasses = totalClasses,
                            classesMissed = classesMissed,
                            subjectAttendance = subjectAttendanceList,
                            weeklyAttendance = weeklyMap,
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
}

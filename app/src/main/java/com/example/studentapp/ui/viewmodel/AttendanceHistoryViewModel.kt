package com.example.studentapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentapp.data.model.Attendance
import com.example.studentapp.data.repository.AttendanceRepository
import com.example.studentapp.data.repository.ClassRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AttendanceHistoryUiState(
    val attendanceList: List<Attendance> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val selectedClassId: String? = null
)

class AttendanceHistoryViewModel(
    private val attendanceRepository: AttendanceRepository,
    private val classRepository: ClassRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AttendanceHistoryUiState())
    val uiState: StateFlow<AttendanceHistoryUiState> = _uiState.asStateFlow()

    fun loadAttendanceHistory(studentId: String, classId: String? = null) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                if (classId != null) {
                    attendanceRepository.getAttendanceByStudentAndClass(studentId, classId)
                        .collect { attendance ->
                            _uiState.value = _uiState.value.copy(
                                attendanceList = attendance,
                                isLoading = false,
                                selectedClassId = classId
                            )
                        }
                } else {
                    attendanceRepository.getAttendanceByStudentId(studentId)
                        .collect { attendance ->
                            _uiState.value = _uiState.value.copy(
                                attendanceList = attendance,
                                isLoading = false,
                                selectedClassId = null
                            )
                        }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load attendance history: ${e.message ?: e.toString()}"
                )
            }
        }
    }

    fun filterByClass(classId: String, studentId: String) {
        _uiState.value = _uiState.value.copy(selectedClassId = classId)
        loadAttendanceHistory(studentId, classId)
    }
}


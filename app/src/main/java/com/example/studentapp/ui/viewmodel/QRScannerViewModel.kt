package com.example.studentapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentapp.data.model.Attendance
import com.example.studentapp.data.repository.AttendanceRepository
import com.example.studentapp.data.repository.ClassRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Date

data class QRScannerUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val isSuccess: Boolean = false
)

class QRScannerViewModel(
    private val attendanceRepository: AttendanceRepository,
    private val classRepository: ClassRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QRScannerUiState())
    val uiState: StateFlow<QRScannerUiState> = _uiState.asStateFlow()

    fun processQRCode(
        qrCodeData: String,
        studentId: String,
        latitude: Double? = null,
        longitude: Double? = null
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null,
                isSuccess = false
            )

            try {
                // Parse QR code data (assuming format: "CLASS_ID:CLASS_NAME")
                val parts = qrCodeData.split(":")
                if (parts.size < 2) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Invalid QR code format"
                    )
                    return@launch
                }

                val classId = parts[0]
                val className = parts[1]

                // Verify class exists
                val classEntity = classRepository.getClassById(classId)
                if (classEntity == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Class not found"
                    )
                    return@launch
                }

                // Check if attendance already marked for today
                val today = Date().time
                val startOfDay = today - (today % (24 * 60 * 60 * 1000))
                val endOfDay = startOfDay + (24 * 60 * 60 * 1000)

                // Check for existing attendance today for this class
                val existingAttendanceList = attendanceRepository.getAttendanceByDateRange(
                    studentId,
                    startOfDay,
                    endOfDay
                ).first()

                val hasExistingAttendance = existingAttendanceList.any { 
                    it.classId == classId && it.status == "Present" 
                }

                if (hasExistingAttendance) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Attendance already marked for this class today",
                        isSuccess = false
                    )
                    return@launch
                }

                // Create attendance record
                val attendance = Attendance(
                    studentId = studentId,
                    classId = classId,
                    date = today,
                    status = "Present",
                    attendanceType = if (latitude != null && longitude != null) "Geo" else "QR",
                    latitude = latitude,
                    longitude = longitude,
                    qrCode = qrCodeData
                )

                attendanceRepository.insertAttendance(attendance)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Attendance marked successfully for $className",
                    isSuccess = true,
                    errorMessage = null
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to process QR code: ${e.message ?: e.toString()}",
                    isSuccess = false
                )
            }
        }
    }

    fun clearMessages() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null,
            isSuccess = false
        )
    }
}


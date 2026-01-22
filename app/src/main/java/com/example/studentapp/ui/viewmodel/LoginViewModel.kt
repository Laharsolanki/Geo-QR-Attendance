package com.example.studentapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentapp.data.repository.StudentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val isLoginSuccessful: Boolean = false,
    val studentId: String? = null,
    val otpSent: Boolean = false,
    val otpCode: String? = null,
    val otpEmail: String? = null,
    val otpVerified: Boolean = false
)

class LoginViewModel(private val studentRepository: StudentRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(studentId: String, password: String) {
        if (studentId.isBlank() || password.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please fill in all fields",
                successMessage = null,
                isLoading = false
            )
            return
        }
        if (password.length < 6) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Password must be at least 6 characters",
                successMessage = null,
                isLoading = false
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val student = studentRepository.getStudentById(studentId)
                if (student != null && student.password == password) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isLoginSuccessful = true,
                        studentId = studentId,
                        errorMessage = null,
                        successMessage = null
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = if (student == null) "Invalid ID" else "Invalid password",
                        successMessage = null,
                        isLoginSuccessful = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Login failed: ${e.message ?: e.toString()}",
                    successMessage = null,
                    isLoginSuccessful = false
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    fun resetLoginState() {
        _uiState.value = LoginUiState()
    }

    fun resetPassword(studentId: String, newPassword: String) {
        if (studentId.isBlank() || newPassword.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please enter Student ID and new password",
                successMessage = null
            )
            return
        }
        if (newPassword.length < 6) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Password must be at least 6 characters",
                successMessage = null
            )
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null, successMessage = null)
            try {
                val student = studentRepository.getStudentById(studentId)
                if (student != null) {
                    studentRepository.updateStudent(student.copy(password = newPassword))
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        successMessage = "Password updated successfully",
                        errorMessage = null
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Invalid ID",
                        successMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Reset failed: ${e.message ?: e.toString()}",
                    successMessage = null
                )
            }
        }
    }

    fun sendOtp(email: String) {
        if (email.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please enter registered email",
                successMessage = null
            )
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null, successMessage = null)
            try {
                val student = studentRepository.getStudentByEmail(email.trim())
                if (student != null) {
                    val otp = (100000..999999).random().toString()
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        otpSent = true,
                        otpCode = otp,
                        otpEmail = email.trim(),
                        otpVerified = false,
                        successMessage = "OTP sent to your email"
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Email not registered",
                        successMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to send OTP: ${e.message ?: e.toString()}",
                    successMessage = null
                )
            }
        }
    }

    fun verifyOtp(email: String, otp: String) {
        if (email.isBlank() || otp.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please enter email and OTP",
                successMessage = null
            )
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null, successMessage = null)
            try {
                val student = studentRepository.getStudentByEmail(email.trim())
                if (student == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Email not registered",
                        successMessage = null
                    )
                    return@launch
                }
                if (_uiState.value.otpCode != otp.trim() || _uiState.value.otpEmail != email.trim()) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Invalid OTP",
                        successMessage = null
                    )
                    return@launch
                }
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "OTP verified. Set new password.",
                    errorMessage = null,
                    otpVerified = true
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Reset failed: ${e.message ?: e.toString()}",
                    successMessage = null
                )
            }
        }
    }

    fun resetPasswordWithVerifiedOtp(email: String, newPassword: String) {
        if (email.isBlank() || newPassword.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please enter email and new password",
                successMessage = null
            )
            return
        }
        if (newPassword.length < 6) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Password must be at least 6 characters",
                successMessage = null
            )
            return
        }
        if (!_uiState.value.otpVerified || _uiState.value.otpEmail != email.trim()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please verify OTP first",
                successMessage = null
            )
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null, successMessage = null)
            try {
                val student = studentRepository.getStudentByEmail(email.trim())
                if (student == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Email not registered",
                        successMessage = null
                    )
                    return@launch
                }
                studentRepository.updateStudent(student.copy(password = newPassword))
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Password updated successfully",
                    errorMessage = null,
                    otpSent = false,
                    otpCode = null,
                    otpEmail = null,
                    otpVerified = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Reset failed: ${e.message ?: e.toString()}",
                    successMessage = null
                )
            }
        }
    }
}


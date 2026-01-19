package com.example.studentapp.ui.screens.attendance

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studentapp.R
import com.example.studentapp.data.database.AttendanceDatabase
import com.example.studentapp.data.model.Attendance
import com.example.studentapp.ui.viewmodel.AttendanceHistoryViewModel
import com.example.studentapp.ui.viewmodel.ViewModelFactory
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceHistoryScreen(
    studentId: String,
    onNavigateBack: () -> Unit,
    viewModel: AttendanceHistoryViewModel = viewModel(
        factory = ViewModelFactory(AttendanceDatabase.getDatabase(LocalContext.current))
    )
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedSubject by remember { mutableStateOf("All Subjects") }
    var selectedStatus by remember { mutableStateOf("All Status") }
    var showSubjectDropdown by remember { mutableStateOf(false) }
    var showStatusDropdown by remember { mutableStateOf(false) }

    LaunchedEffect(studentId) {
        viewModel.loadAttendanceHistory(studentId)
    }

    val filteredAttendance = remember(uiState.attendanceList, selectedSubject, selectedStatus) {
        uiState.attendanceList.filter { attendance ->
            val subjectMatch = selectedSubject == "All Subjects" || attendance.classId == selectedSubject
            val statusMatch = selectedStatus == "All Status" || attendance.status == selectedStatus
            subjectMatch && statusMatch
        }
    }

    val totalRecords = filteredAttendance.size
    val presentCount = filteredAttendance.count { it.status == "Present" }
    val absentCount = filteredAttendance.count { it.status == "Absent" }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF5F5F5),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        IconButton(onClick = onNavigateBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                        Image(
                            painter = painterResource(id = R.drawable.uvpce_logo),
                            contentDescription = "UVPCE Logo",
                            modifier = Modifier
                                .width(100.dp)
                                .height(32.dp),
                            contentScale = ContentScale.Fit
                        )
                        Column {
                            Text(
                                text = "Attendance History",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                            Text(
                                text = "Complete attendance records",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                fontSize = 12.sp
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Summary Cards
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SummaryCard(
                            value = totalRecords.toString(),
                            label = "Total Records",
                            color = Color(0xFF757575),
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            value = presentCount.toString(),
                            label = "Present",
                            color = Color(0xFF4CAF50),
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            value = absentCount.toString(),
                            label = "Absent",
                            color = Color(0xFFF44336),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Attendance Records Section
                item {
                    Text(
                        text = "Attendance Records",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Text(
                        text = "View and filter your attendance history",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // Filter Dropdowns
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Subject Filter
                        Box(modifier = Modifier.weight(1f)) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showSubjectDropdown = true },
                                shape = RoundedCornerShape(8.dp),
                                color = if (showSubjectDropdown) Color(0xFFE0E0E0) else Color.White,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    Color(0xFFE0E0E0)
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = selectedSubject,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontSize = 14.sp
                                    )
                                    Icon(
                                        imageVector = Icons.Default.ArrowDropDown,
                                        contentDescription = "Dropdown",
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }

                            DropdownMenu(
                                expanded = showSubjectDropdown,
                                onDismissRequest = { showSubjectDropdown = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("All Subjects") },
                                    onClick = {
                                        selectedSubject = "All Subjects"
                                        showSubjectDropdown = false
                                    }
                                )
                                // Add more subjects from classes
                                uiState.attendanceList.map { it.classId }.distinct().forEach { classId ->
                                    DropdownMenuItem(
                                        text = { Text(classId) },
                                        onClick = {
                                            selectedSubject = classId
                                            showSubjectDropdown = false
                                        }
                                    )
                                }
                            }
                        }

                        // Status Filter
                        Box(modifier = Modifier.weight(1f)) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showStatusDropdown = true },
                                shape = RoundedCornerShape(8.dp),
                                color = if (showStatusDropdown) Color(0xFFE0E0E0) else Color.White,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    Color(0xFFE0E0E0)
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = selectedStatus,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontSize = 14.sp
                                    )
                                    Icon(
                                        imageVector = Icons.Default.ArrowDropDown,
                                        contentDescription = "Dropdown",
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }

                            DropdownMenu(
                                expanded = showStatusDropdown,
                                onDismissRequest = { showStatusDropdown = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("All Status") },
                                    onClick = {
                                        selectedStatus = "All Status"
                                        showStatusDropdown = false
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Present") },
                                    onClick = {
                                        selectedStatus = "Present"
                                        showStatusDropdown = false
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Absent") },
                                    onClick = {
                                        selectedStatus = "Absent"
                                        showStatusDropdown = false
                                    }
                                )
                            }
                        }
                    }
                }

                // Attendance Records List
                items(filteredAttendance) { attendance ->
                    AttendanceHistoryCard(attendance = attendance)
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = color
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun AttendanceHistoryCard(attendance: Attendance) {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    val date = Date(attendance.date)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Date and Time Column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Date",
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFF757575)
                    )
                    Text(
                        text = dateFormat.format(date),
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 14.sp
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = "Time",
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFF757575)
                    )
                    Text(
                        text = timeFormat.format(date),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        fontSize = 12.sp
                    )
                }
            }

            // Subject and Location Column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = attendance.classId,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                if (attendance.latitude != null && attendance.longitude != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            modifier = Modifier.size(14.dp),
                            tint = Color(0xFF757575)
                        )
                        Text(
                            text = "Room ${attendance.classId.takeLast(3)}, Building",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Status Badge
            Surface(
                color = when (attendance.status) {
                    "Present" -> Color(0xFF4CAF50)
                    "Absent" -> Color(0xFFF44336)
                    else -> Color(0xFF757575)
                },
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = attendance.status,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

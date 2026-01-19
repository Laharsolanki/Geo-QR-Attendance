# QR Attendance System - Student App

A modern Android application built with Jetpack Compose for student attendance management using QR codes and geolocation.

## Features

- **User Authentication**: Secure login system for students
- **Dashboard**: Overview of attendance, classes, and recent activity
- **QR Code Scanner**: Scan QR codes to mark attendance with camera integration
- **Geolocation**: Track attendance with GPS coordinates (optional)
- **Attendance History**: View detailed attendance records
- **Profile Management**: View and update student profile information
- **Room Database**: Local database for offline data storage

## Technology Stack

- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room Database
- **Camera**: CameraX for QR code scanning
- **ML Kit**: Barcode scanning
- **Navigation**: Navigation Compose
- **Location Services**: Google Play Services Location
- **Dependency Injection**: Manual ViewModel Factory

## Project Structure

```
app/src/main/java/com/example/studentapp/
├── data/
│   ├── dao/                    # Data Access Objects (Room)
│   │   ├── AttendanceDao.kt
│   │   ├── ClassDao.kt
│   │   └── StudentDao.kt
│   ├── database/               # Room Database setup
│   │   ├── AttendanceDatabase.kt
│   │   └── Converters.kt
│   ├── model/                  # Data models/entities
│   │   ├── Attendance.kt
│   │   ├── ClassEntity.kt
│   │   └── Student.kt
│   └── repository/             # Repository layer
│       ├── AttendanceRepository.kt
│       ├── ClassRepository.kt
│       └── StudentRepository.kt
├── navigation/                 # Navigation setup
│   └── NavGraph.kt
├── ui/
│   ├── screens/                # UI Screens
│   │   ├── attendance/
│   │   │   └── AttendanceHistoryScreen.kt
│   │   ├── dashboard/
│   │   │   └── DashboardScreen.kt
│   │   ├── login/
│   │   │   └── LoginScreen.kt
│   │   ├── profile/
│   │   │   └── ProfileScreen.kt
│   │   └── qrscanner/
│   │       └── QRScannerScreen.kt
│   ├── theme/                  # Theme and styling
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   └── viewmodel/              # ViewModels
│       ├── AttendanceHistoryViewModel.kt
│       ├── DashboardViewModel.kt
│       ├── LoginViewModel.kt
│       ├── ProfileViewModel.kt
│       ├── QRScannerViewModel.kt
│       └── ViewModelFactory.kt
├── utils/                      # Utility classes
│   └── DatabaseInitializer.kt  # Sample data initialization
└── MainActivity.kt
```

## Setup Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 26 (Android 8.0) or higher
- Kotlin 2.0.21 or later

### Installation

1. Clone the repository or open the project in Android Studio
2. Sync Gradle files to download dependencies
3. Build the project (Build > Make Project)
4. Run the app on an emulator or physical device

### Sample Login Credentials

The app includes sample data that is automatically initialized:

**Student 1:**
- Student ID: `STU001`
- Password: `password123`
- Name: Prancy Patel
- Email: prancy.patel@uvpce.ac.in
- Department: Computer Engineering
- Semester: 6

**Student 2:**
- Student ID: `STU002`
- Password: `password123`
- Name: Jane Smith
- Email: jane.smith@uvpce.ac.in
- Department: Electrical Engineering
- Semester: 6

### Sample QR Code Format

QR codes should follow this format:
```
CLASS_ID:CLASS_NAME
```

Example:
```
CS101:Introduction to Programming
```

The app includes sample classes:
- CS101: Introduction to Programming
- CS201: Data Structures
- EE101: Circuit Analysis

## Permissions

The app requires the following permissions:
- `CAMERA`: For QR code scanning
- `ACCESS_FINE_LOCATION`: For geolocation-based attendance (optional)
- `ACCESS_COARSE_LOCATION`: For approximate location
- `INTERNET`: For potential future API integration

## Key Features Implementation

### 1. Login Screen
- Clean, modern UI with Material Design 3
- Input validation
- Error handling and display
- Secure password field with visibility toggle

### 2. Dashboard
- Welcome message with student name
- Quick action buttons for scanning QR and viewing history
- Recent attendance cards
- Class list with schedule information
- Navigation bar for easy access to different sections

### 3. QR Scanner
- Real-time camera preview using CameraX
- ML Kit Barcode Scanning for QR code detection
- Automatic attendance marking on successful scan
- Geolocation integration (optional)
- Success/error message display
- Duplicate attendance prevention

### 4. Attendance History
- Chronological list of all attendance records
- Filter by date range
- Display attendance type (QR, Geo, Manual)
- Show location coordinates if available
- Status badges (Present, Late, Absent)

### 5. Profile Screen
- Student information display
- Profile picture placeholder
- Edit functionality (can be extended)
- Logout option

## Database Schema

### Student Table
- studentId (Primary Key)
- name
- email
- phone (optional)
- department (optional)
- semester (optional)
- password

### Class Table
- classId (Primary Key)
- className
- subjectName
- instructorName
- schedule
- location (optional)

### Attendance Table
- id (Primary Key, Auto-generated)
- studentId (Foreign Key)
- classId (Foreign Key)
- date (Timestamp)
- status (Present/Absent/Late)
- attendanceType (QR/Geo/Manual)
- latitude (optional)
- longitude (optional)
- qrCode (optional)

## Customization

### Colors
Edit `app/src/main/java/com/example/studentapp/ui/theme/Color.kt` to customize the app colors.

### Theme
Modify `app/src/main/java/com/example/studentapp/ui/theme/Theme.kt` for theme customization.

### Sample Data
Edit `app/src/main/java/com/example/studentapp/utils/DatabaseInitializer.kt` to add or modify sample data.

## Future Enhancements

- [ ] Backend API integration
- [ ] Push notifications for class reminders
- [ ] Attendance statistics and charts
- [ ] Export attendance to PDF/CSV
- [ ] Biometric authentication
- [ ] Dark mode support
- [ ] Multi-language support
- [ ] Offline sync capability

## Troubleshooting

### Camera Not Working
- Ensure camera permission is granted
- Check if device has a camera
- Try restarting the app

### Location Not Available
- Ensure location permissions are granted
- Check if location services are enabled
- Note: Location is optional for QR-based attendance

### Build Errors
- Clean and rebuild the project (Build > Clean Project, then Build > Rebuild Project)
- Invalidate caches (File > Invalidate Caches)
- Ensure all dependencies are synced

## Contributing

Feel free to contribute to this project by:
1. Forking the repository
2. Creating a feature branch
3. Making your changes
4. Submitting a pull request

## License

This project is provided as-is for educational purposes.

## Contact

For issues or questions, please create an issue in the repository.

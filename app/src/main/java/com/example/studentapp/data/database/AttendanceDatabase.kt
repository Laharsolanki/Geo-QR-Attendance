package com.example.studentapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.studentapp.data.dao.AttendanceDao
import com.example.studentapp.data.dao.ClassDao
import com.example.studentapp.data.dao.StudentDao
import com.example.studentapp.data.model.Attendance
import com.example.studentapp.data.model.ClassEntity
import com.example.studentapp.data.model.Student

@Database(
    entities = [Student::class, ClassEntity::class, Attendance::class],
    version = 1,
    exportSchema = false
)
abstract class AttendanceDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao
    abstract fun classDao(): ClassDao
    abstract fun attendanceDao(): AttendanceDao

    companion object {
        @Volatile
        private var INSTANCE: AttendanceDatabase? = null

        fun getDatabase(context: Context): AttendanceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AttendanceDatabase::class.java,
                    "attendance_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


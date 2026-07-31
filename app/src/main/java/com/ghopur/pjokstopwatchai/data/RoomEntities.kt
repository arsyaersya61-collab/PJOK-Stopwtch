package com.ghopur.pjokstopwatchai.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val studentClass: String,
    val gender: String, // "L" or "P"
    val age: Int,
    val nisn: String = "",
    val academicYear: String = "2026/2027",
    val createdAt: String
)

@Entity(tableName = "test_results")
data class TestResultEntity(
    @PrimaryKey val id: String,
    val studentId: String,
    val studentName: String,
    val studentClass: String,
    val gender: String,
    val testCode: String,
    val testName: String,
    val rawValue: Double,
    val formattedValue: String,
    val score: Int,
    val category: String,
    val unit: String,
    val date: String,
    val note: String = ""
)

@Entity(tableName = "attendance")
data class AttendanceEntity(
    @PrimaryKey val id: String,
    val studentId: String,
    val date: String,
    val status: String, // "Hadir", "Sakit", "Izin", "Alpa"
    val note: String = ""
)

@Entity(tableName = "school_settings")
data class SchoolSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val schoolName: String = "SD Negeri Padasari 02",
    val teacherName: String = "M Abdul Ghopur, S.Pd.",
    val teacherNip: String = "198710192025211077",
    val headmasterName: String = "Napsin, S.Pd.SD",
    val headmasterNip: String = "196803121992031008",
    val kbmScore: Int = 75,
    val appTitle: String = "PJOK STOPWATCH AI",
    val appAuthor: String = "M Abdul Ghopur, S.Pd.",
    val academicYear: String = "2026/2027",
    val semester: String = "Ganjil"
)

@Dao
interface StudentDao {
    @Query("SELECT * FROM students ORDER BY name ASC")
    fun getAllStudents(): Flow<List<StudentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: StudentEntity)

    @Delete
    suspend fun deleteStudent(student: StudentEntity)
}

@Dao
interface TestResultDao {
    @Query("SELECT * FROM test_results ORDER BY date DESC")
    fun getAllResults(): Flow<List<TestResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: TestResultEntity)

    @Delete
    suspend fun deleteResult(result: TestResultEntity)

    @Query("DELETE FROM test_results")
    suspend fun clearAll()
}

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance ORDER BY date DESC")
    fun getAllAttendance(): Flow<List<AttendanceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(attendance: AttendanceEntity)
}

@Dao
interface SettingsDao {
    @Query("SELECT * FROM school_settings WHERE id = 1")
    fun getSettings(): Flow<SchoolSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSettings(settings: SchoolSettingsEntity)
}

@Database(
    entities = [StudentEntity::class, TestResultEntity::class, AttendanceEntity::class, SchoolSettingsEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PJOKDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao
    abstract fun testResultDao(): TestResultDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun settingsDao(): SettingsDao
}

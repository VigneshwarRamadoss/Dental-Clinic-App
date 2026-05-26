package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val doctorName: String,
    val serviceName: String,
    val dateStr: String,
    val timeStr: String,
    val status: String,
    val isUpcoming: Boolean
)

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments ORDER BY id DESC")
    fun getAllAppointments(): Flow<List<AppointmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: AppointmentEntity)

    @Query("DELETE FROM appointments WHERE id = :id")
    suspend fun deleteAppointment(id: Int)
}

@Database(entities = [AppointmentEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appointmentDao(): AppointmentDao
}

class AppointmentRepository(private val dao: AppointmentDao) {
    val allAppointments: Flow<List<AppointmentEntity>> = dao.getAllAppointments()
    
    suspend fun insert(appointment: AppointmentEntity) {
        dao.insertAppointment(appointment)
    }

    suspend fun delete(id: Int) {
        dao.deleteAppointment(id)
    }
}

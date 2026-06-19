package com.mindlift.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mindlift.app.model.RoutineEntity

@Dao
interface RoutineDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(routine: RoutineEntity)

    @Query("SELECT * FROM routines")
    suspend fun getAll(): List<RoutineEntity>

    @Query("DELETE FROM routines WHERE id = :id")
    suspend fun deleteById(id: String)
}

package com.mindlift.app.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.mindlift.app.data.Converters

@Entity(tableName = "routines")
@TypeConverters(Converters::class)
data class RoutineEntity(
    @PrimaryKey val id: String,
    val name: String,
    val exercises: List<String>, // <--- Faltaba esta coma aquí
    val date: String
)
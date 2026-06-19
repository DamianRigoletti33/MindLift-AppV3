package com.mindlift.app.repository

import com.mindlift.app.data.RoutineDao
import com.mindlift.app.model.RoutineEntity

class RoutineRepository(private val routineDao: RoutineDao) {
    suspend fun save(routine: RoutineEntity){
        routineDao.insert(routine)
    }

    suspend fun all(): List<RoutineEntity>{
        return routineDao.getAll()
    }

    suspend fun delete(id: String){
        routineDao.deleteById(id)
    }
}

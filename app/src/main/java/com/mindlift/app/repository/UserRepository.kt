package com.mindlift.app.repository


import com.mindlift.app.data.UserDao
import com.mindlift.app.model.UserEntity

class UserRepository(private val dao: UserDao){

    suspend fun register(user: UserEntity){
        dao.insert(user)
    }

    suspend fun findByEmail(email: String): UserEntity? {
        return dao.findByEmail(email)
    }
}

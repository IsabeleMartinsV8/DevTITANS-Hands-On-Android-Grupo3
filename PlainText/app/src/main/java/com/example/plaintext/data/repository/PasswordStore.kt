package com.example.plaintext.data.repository

import com.example.plaintext.data.dao.PasswordDao
import com.example.plaintext.data.model.Password
import com.example.plaintext.data.model.PasswordInfo
import kotlinx.coroutines.flow.Flow

interface PasswordDBStore {
    fun getList(): Flow<List<Password>>
    suspend fun add(password: Password): Long
    suspend fun update(password: Password)
    suspend fun delete(password: Password)
    suspend fun get(id: Int): Password?
    suspend fun save(passwordInfo: PasswordInfo)
    fun isEmpty(): Flow<Boolean>
}

class LocalPasswordDBStore(private val passwordDao: PasswordDao) : PasswordDBStore {
    override fun getList() = passwordDao.getAll()
    override suspend fun add(password: Password) = passwordDao.insert(password)
    override suspend fun update(password: Password) = passwordDao.update(password)
    override suspend fun delete(password: Password) { passwordDao.delete(password) }
    override suspend fun get(id: Int) = passwordDao.getById(id)
    override suspend fun save(passwordInfo: PasswordInfo) {
        val password = passwordInfo.toEntity()
        if (password.id == 0) add(password) else update(password)
    }
    override fun isEmpty() = passwordDao.isEmpty()
}

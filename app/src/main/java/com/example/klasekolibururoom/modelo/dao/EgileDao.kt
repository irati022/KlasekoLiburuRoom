package com.example.klasekolibururoom.modelo.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.klasekolibururoom.modelo.entitateak.EgileEntity
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity

@Dao
interface EgileDao {

    @Insert(onConflict = androidx.room.OnConflictStrategy.IGNORE)
    suspend fun insert(egile: EgileEntity): Long

    @Insert(onConflict = androidx.room.OnConflictStrategy.IGNORE)
    suspend fun insertAll(egileak: List<EgileEntity>)

    @Update
    suspend fun update(egile: EgileEntity)

    @Delete
    suspend fun delete(egile: EgileEntity)

    @Query("SELECT * FROM egileak")
    suspend fun getAll(): List<LiburuEntity>

    @Query("SELECT * FROM egileak WHERE nan = :id")
    suspend fun getById(id: Int): EgileEntity?
}

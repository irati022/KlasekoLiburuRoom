package com.example.klasekolibururoom.modelo.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity

@Dao
interface LiburuDao {

    @Insert(onConflict = androidx.room.OnConflictStrategy.IGNORE)
    suspend fun insert(liburu: LiburuEntity): Long

    @Insert(onConflict = androidx.room.OnConflictStrategy.IGNORE)
    suspend fun insertAll(liburuak: List<LiburuEntity>)

    @Update
    suspend fun update(liburu: LiburuEntity)

    @Delete
    suspend fun delete(liburu: LiburuEntity)

    @Query("SELECT * FROM liburuak")
    suspend fun getAll(): List<LiburuEntity>

    @Query("SELECT * FROM liburuak WHERE id = :id")
    suspend fun getById(id: Int): LiburuEntity?
}



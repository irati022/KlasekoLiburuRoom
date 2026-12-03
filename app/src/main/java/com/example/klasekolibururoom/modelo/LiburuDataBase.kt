package com.example.klasekolibururoom.modelo

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.klasekolibururoom.modelo.dao.EgileDao
import com.example.klasekolibururoom.modelo.dao.LiburuDao
import com.example.klasekolibururoom.modelo.entitateak.EgileEntity
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity

@Database(entities = [EgileEntity::class, LiburuEntity::class], version = 2, exportSchema = false)
abstract class LiburuDataBase: RoomDatabase() {

    //ROOM-ek automatikoko inplementatuko du
   abstract fun liburuakDAO(): LiburuDao

    abstract fun egileaDAO(): EgileDao
}

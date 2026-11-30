package com.example.klasekolibururoom.modelo

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity
import com.example.klasekolibururoom.modelo.dao.LiburuDao
import com.example.klasekolibururoom.modelo.entitateak.EgileEntity

@Database(entities = [LiburuEntity::class], version = 1)
abstract class LiburuDataBase: RoomDatabase() {

    //ROOM-ek automatikoko inplementatuko du
    abstract fun liburuakDAO(): LiburuDao

    //abstract fun egileaDAO(): EgileaDao
}

package com.example.klasekolibururoom.modelo.entitateak

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "egileak",
    indices = [androidx.room.Index(value = ["email"], unique = true)])
data class EgileEntity (
    @PrimaryKey
    val nan: String,
    val email: String,
    val izenAbizenak: String,
    val jaiotzeData: String,
    val argitaratutakoLiburuKopurua: Int
)


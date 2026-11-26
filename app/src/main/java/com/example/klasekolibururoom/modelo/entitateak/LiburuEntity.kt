package com.example.klasekolibururoom.modelo.entitateak

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "liburuak")
data class LiburuEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long? = null,

    val izenburua: String,
    val egilea: String,
    val data: String?
)


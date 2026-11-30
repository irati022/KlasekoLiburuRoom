package com.example.klasekolibururoom.modelo.entitateak

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "liburuak",
    indices = [
        Index(value = ["izenburua", "egilea"], unique = true)
    ]
)
data class LiburuEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val izenburua: String,
    val egilea: String,
    val data: String?
)
package com.example.klasekolibururoom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room

import com.example.klasekolibururoom.modelo.LiburuDataBase

import com.example.klasekolibururoom.ui.pantailak.NireAplikazioa
import com.example.klasekolibururoom.ui.theme.KlasekoLiburuRoomTheme

import com.example.klasekolibururoom.viewModel.EgileViewModel
import com.example.klasekolibururoom.viewModel.LiburuViewModel
import kotlin.jvm.java

class MainActivity : ComponentActivity() {

    private lateinit var dbEgile: LiburuDataBase
    private lateinit var dbLiburu: LiburuDataBase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Egileen datu-basea sortzen du
        dbEgile = Room.databaseBuilder(
            application,
            LiburuDataBase::class.java,
            "egile-database"
        ).build()

        // Liburuen datu-basea sortzen du
        dbLiburu = Room.databaseBuilder(
            application,
            LiburuDataBase::class.java,
            "liburu-database"
        ).build()

        // DAO-ak sortzen ditu
        val egileDao = dbEgile.egileaDAO()
        val liburuDao = dbLiburu.liburuakDAO()

        // ViewModel-ak sortzen ditu
        val egileViewModel = EgileViewModel(
            egileDao,
            application
        )

        val liburuViewModel = LiburuViewModel(
            liburuDao,
            application
        )

        // Aplikazioa abiarazten du
        setContent {
            KlasekoLiburuRoomTheme {

                NireAplikazioa(
                    liburuViewModel = liburuViewModel,
                    egileViewModel = egileViewModel
                )

            }
        }
    }
}

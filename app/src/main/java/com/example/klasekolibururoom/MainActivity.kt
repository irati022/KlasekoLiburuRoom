package com.example.klasekolibururoom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.klasekolibururoom.modelo.LiburuDataBase
import com.example.klasekolibururoom.ui.pantailak.LiburuakPantaila
import com.example.klasekolibururoom.ui.theme.KlasekoLiburuRoomTheme
import com.example.klasekolibururoom.viewModel.LiburuViewModel

class MainActivity : ComponentActivity() {

    private lateinit var db: LiburuDataBase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        db = Room.databaseBuilder (
            application, LiburuDataBase::class.java, "liburu-database"
        ).build ()

        val dao = db.liburuakDAO()
        val viewModel = LiburuViewModel(dao, application)

        setContent {
            KlasekoLiburuRoomTheme {
                LiburuakPantaila(viewModel)
            }
        }
    }
}



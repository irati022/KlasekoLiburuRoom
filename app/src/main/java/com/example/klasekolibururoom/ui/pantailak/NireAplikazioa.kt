package com.example.klasekolibururoom.ui.pantailak

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.klasekolibururoom.viewModel.EgileViewModel
import com.example.klasekolibururoom.viewModel.LiburuViewModel

@Composable
fun NireAplikazioa(
    liburuViewModel: LiburuViewModel,
    egileViewModel: EgileViewModel
) {
    // Une honetan erakusten den pantaila
    var pantaila by remember { mutableStateOf("hasiera") }

    // Atzera botoia sakatzean hasierako menura itzuli
    BackHandler(enabled = pantaila != "hasiera") {
        pantaila = "hasiera"
    }

    when (pantaila) {

        "hasiera" -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Klaseko Liburu Room",
                    fontSize = 26.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { pantaila = "liburuak" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Liburuak")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { pantaila = "egileak" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Egileak")
                }
            }
        }

        "liburuak" -> {
            LiburuakPantaila(viewModel = liburuViewModel)
        }

        "egileak" -> {
            EgileakPantaila(viewModel = egileViewModel)
        }
    }
}

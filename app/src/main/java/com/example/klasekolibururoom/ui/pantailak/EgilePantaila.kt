package com.example.klasekolibururoom.ui.pantailak

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.klasekolibururoom.modelo.entitateak.EgileEntity
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity
import com.example.klasekolibururoom.viewModel.EgileViewModel
import com.example.klasekolibururoom.viewModel.LiburuViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EgileakPantaila(viewModel: EgileViewModel) {
    // --- Egoerak ---
    val egileak by viewModel.egileak.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getEgilea()
    }

    var nan by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var izenAbizenak by remember { mutableStateOf("") }
    var jaiotzeData by remember { mutableStateOf("") }
    var argitaratutakoLiburuKopurua by remember { mutableStateOf("") }

    var showData by remember { mutableStateOf(false) }

    // --- Pantaila ---
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Egileak (Room adibidea)") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            // --- NAN ---
            Text(
                text = "Egilearen NAN:",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = nan,
                onValueChange = { nan = it },
                placeholder = { Text("Idatzi nan") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- email ---
            Text(
                text = "Egilearen email:",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Idatzi egilearen email") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- izen-abizenak ---
            Text(
                text = "Izen Abizenak: ",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = izenAbizenak,
                onValueChange = { izenAbizenak = it },
                placeholder = { Text("Idatzi izen abizenak") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- jaiotze data ---

            Text(
                text = "Jaiotze data: ",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = jaiotzeData,
                onValueChange = { jaiotzeData = it },
                placeholder = { Text("Idatzi jaiotze data") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- argitaratutako liburu kopurua ---

            Text(
                text = "Argitaratutako Liburu Kopurua: ",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = argitaratutakoLiburuKopurua,
                onValueChange = { argitaratutakoLiburuKopurua = it },
                placeholder = { Text("Idatzi argitaratutako liburu kopurua") },
                modifier = Modifier.fillMaxWidth()
            )


            // --- Botoiak ---
            if (egileak.isEmpty()) {
                Button(
                    onClick = { viewModel.prePopulate() },
                    modifier = Modifier.padding(top = 24.dp)
                ) {
                    Text("Pre-populazioa")
                }
            } else {
                Button(
                    onClick = { showData = true },
                    modifier = Modifier.padding(top = 24.dp)
                ) {
                    Text("Erakutsi egile guztiak")
                }
            }

            Button(
                onClick = {
                    if (nan.isNotBlank() && email.isNotBlank() && izenAbizenak.isNotBlank() && jaiotzeData.isNotBlank() && argitaratutakoLiburuKopurua.isNotBlank()) {
                        viewModel.insert(
                            EgileEntity(
                                nan = nan,
                                email = email,
                                izenAbizenak = izenAbizenak,
                                jaiotzeData = jaiotzeData,
                                argitaratutakoLiburuKopurua = argitaratutakoLiburuKopurua.toInt()
                                )
                        ) { idSortuta ->

                            if (idSortuta == -1L) {
                                Toast.makeText(
                                    viewModel.getApplication(),
                                    "Errorea egilea sartzean",
                                    Toast.LENGTH_SHORT
                                ).show()

                            } else {
                                Toast.makeText(
                                    viewModel.getApplication(),
                                    "Egilea sortuta ID: $idSortuta",
                                    Toast.LENGTH_SHORT
                                ).show()

                                // Eremuak garbitzen ditu
                                nan = ""
                                email= ""
                                izenAbizenak = ""
                                jaiotzeData = ""
                                argitaratutakoLiburuKopurua = ""
                            }
                        }
                    }
                }
            ) {
                Text("Egilea gehitu")
            }
            // --- Liburuen zerrenda ---
            if (showData) {
                egileak.forEach { egile ->
                    Text(
                        text = """
                            Nan: ${egile.nan}
                            Email: ${egile.email}
                            Izen Abizenak: ${egile.izenAbizenak}
                            Jaiotze Data: ${egile.jaiotzeData}
                            Argitaratutako Liburu Kopurua: ${egile.argitaratutakoLiburuKopurua}
                        """.trimIndent(),
                        fontSize = 16.sp,
                        modifier = Modifier.padding(top = 24.dp)
                    )
                }
            }
        }
    }
}


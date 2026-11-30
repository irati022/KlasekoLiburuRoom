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
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity
import com.example.klasekolibururoom.viewModel.LiburuViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiburuakPantaila(viewModel: LiburuViewModel) {
    // --- Egoerak ---
    val liburuak by viewModel.liburuak.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getBooks()
    }

    var izenburua by remember { mutableStateOf("") }
    var egilea by remember { mutableStateOf("") }
    var data by remember { mutableStateOf("") }
    var showData by remember { mutableStateOf(false) }

    // --- Pantaila ---
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Liburuak (Room adibidea)") }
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
            // --- Izenburua ---
            Text(
                text = "Liburuaren izenburua:",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = izenburua,
                onValueChange = { izenburua = it },
                placeholder = { Text("Idatzi izenburua") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- Egilea ---
            Text(
                text = "Liburuaren egilea:",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = egilea,
                onValueChange = { egilea = it },
                placeholder = { Text("Idatzi egilearen izena") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- Argitalpen-data ---
            Text(
                text = "Argitalpen-data:",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            OutlinedTextField(
                value = data,
                onValueChange = { data = it },
                placeholder = { Text("Idatzi argitalpen-data") },
                modifier = Modifier.fillMaxWidth()
            )

            // --- Botoiak ---
            if (liburuak.isEmpty()) {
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
                    Text("Erakutsi liburu guztiak")
                }
            }

            Button(
                onClick = {
                    if (izenburua.isNotBlank() && egilea.isNotBlank() && data.isNotBlank()) {
                        viewModel.insert(
                            LiburuEntity(
                                izenburua = izenburua,
                                egilea = egilea,
                                data = data
                            )
                        ) { idSortuta ->

                            if (idSortuta == -1L) {
                                Toast.makeText(
                                    viewModel.getApplication(),
                                    "Errorea liburua sartzean",
                                    Toast.LENGTH_SHORT
                                ).show()

                            } else {
                                Toast.makeText(
                                    viewModel.getApplication(),
                                    "Liburua sortuta ID: $idSortuta",
                                    Toast.LENGTH_SHORT
                                ).show()

                                // Eremuak garbitzen ditu
                                izenburua = ""
                                egilea = ""
                                data = ""
                            }
                        }
                    }
                }
            ) {
                Text("Liburua gehitu")
            }
            // --- Liburuen zerrenda ---
            if (showData) {
                liburuak.forEach { liburu ->
                    Text(
                        text = """
                            Izenburua: ${liburu.izenburua}
                            Egilea: ${liburu.egilea}
                            Argitalpen-data: ${liburu.data}
                        """.trimIndent(),
                        fontSize = 16.sp,
                        modifier = Modifier.padding(top = 24.dp)
                    )
                }
            }
        }
    }
}


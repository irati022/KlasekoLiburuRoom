package com.example.klasekolibururoom.viewModel

import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.klasekolibururoom.modelo.entitateak.EgileEntity
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EgileViewModel {
    var nana by mutableStateOf("")
    var email by mutableStateOf("")
    var izenAbizenak by mutableStateOf("")
    var jaiotzeData by mutableStateOf("")
    var argitaratutakoLiburuKopurua by mutableStateOf("")


    private val _liburuak = MutableStateFlow<List<LiburuEntity>>(emptyList())
    val liburuak: StateFlow<List<LiburuEntity>> = _liburuak


    private suspend fun showToast(message: String) {
        withContext(Dispatchers.Main) {
            Toast.makeText(getApplication(), message, Toast.LENGTH_SHORT).show()
        }
    }

    //Aurrepopulazioa kargatu zerrenda
    // Aurrepopulazioa: liburuak datu-basean sartzen ditu
    fun prePopulate() {

        val egileakPre = listOf(
            EgileEntity(nan = "2222222L", email = "aiza@gmail.com", izenAbizenak = "Aiza Madrazo", jaiotzeData = "2006", argitaratutakoLiburuKopurua = 1),
            EgileEntity(nan = "3333333P", email = "kira@gmail.com", izenAbizenak = "Kira Arratibel", jaiotzeData = "2000", argitaratutakoLiburuKopurua = 1),
            EgileEntity(nan = "4444444U", email = "billie@gmail.com", izenAbizenak = "Billie Arratibel", jaiotzeData = "2000", argitaratutakoLiburuKopurua = 1),
            EgileEntity(nan = "5555555O", email = "kai@gmail.com", izenAbizenak = "Kai Garcia", jaiotzeData = "2025", argitaratutakoLiburuKopurua = 1),
            EgileEntity(nan = "7777777A", email = "lander@gmail.com", izenAbizenak = "Lander Ballaz", jaiotzeData = "2003", argitaratutakoLiburuKopurua = 1),
        )

        viewModelScope.launch {
            try {
                // Liburu guztiak sartzen ditu
                dao.insertAll(egileakPre)

                // Datu-baseko zerrenda eguneratzen du
                val zerrenda = dao.getAll()
                _liburuak.value = zerrenda

                showToast("Liburuak ondo gehitu dira")

            } catch (e: Exception) {
                showToast("Errorea datuak sartzean: ${e.message ?: ""}")
            }
        }
    }

    fun getBooks() {
        viewModelScope.launch {
            try{
                val zerrenda = dao.getAll()
                _liburuak.value = zerrenda
            } catch (e: Exception) {
                showToast("Errorea liburuak irakurtzean: ${e.message ?: ""}")
            }
        }
    }

    fun insert(
        liburu: LiburuEntity,
        onResult: (Long) -> Unit
    ) {
        viewModelScope.launch {
            try {
                // Liburua datu-basean gordetzen du
                val id = dao.insert(liburu)

                // Lortutako IDa itzultzen du
                onResult(id)

            } catch (e: Exception) {
                showToast("Errorea liburua gehitzean: ${e.message ?: ""}")
            }
        }
    }
}
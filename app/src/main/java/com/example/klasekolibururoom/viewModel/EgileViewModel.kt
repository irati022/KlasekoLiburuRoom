package com.example.klasekolibururoom.viewModel

import android.app.Application
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.klasekolibururoom.modelo.dao.EgileDao
import com.example.klasekolibururoom.modelo.entitateak.EgileEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EgileViewModel(private val dao: EgileDao, application: Application) : AndroidViewModel(application) {
    var nana by mutableStateOf("")
    var email by mutableStateOf("")
    var izenAbizenak by mutableStateOf("")
    var jaiotzeData by mutableStateOf("")
    var argitaratutakoLiburuKopurua by mutableStateOf("")


    private val _egileak = MutableStateFlow<List<EgileEntity>>(emptyList())
    val egileak: StateFlow<List<EgileEntity>> = _egileak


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

                val zerrenda = dao.getAll()
                _egileak.value = zerrenda

                showToast("Egilea ondo gehitu dira")

            } catch (e: Exception) {
                showToast("Errorea datuak sartzean: ${e.message ?: ""}")
            }
        }
    }

    fun getEgilea() {
        viewModelScope.launch {
            try{
                val zerrenda = dao.getAll()
                _egileak.value = zerrenda
            } catch (e: Exception) {
                showToast("Errorea egilea irakurtzean: ${e.message ?: ""}")
            }
        }
    }

    fun insert(
        egile: EgileEntity,
        onResult: (Long) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val id = dao.insert(egile)

                onResult(id)

            } catch (e: Exception) {
                showToast("Errorea egilea gehitzean: ${e.message ?: ""}")
            }
        }
    }
}
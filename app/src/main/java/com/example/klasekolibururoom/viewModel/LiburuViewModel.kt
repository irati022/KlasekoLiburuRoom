package com.example.klasekolibururoom.viewModel

import android.app.Application
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.klasekolibururoom.modelo.dao.LiburuDao
import com.example.klasekolibururoom.modelo.entitateak.LiburuEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LiburuViewModel(private val dao: LiburuDao, application: Application) : AndroidViewModel(application) {

    var izenburua by mutableStateOf("")
    var egilea by mutableStateOf("")
    var data by mutableStateOf("")

    /*
    La idea es aplicar encapsulación:
        _liburuak es privada → solo el ViewModel puede modificarla.
        liburuak es pública → la UI puede leerla, pero no modificarla.
     */
    private val _liburuak = MutableStateFlow<List<LiburuEntity>>(emptyList())
    val liburuak: StateFlow<List<LiburuEntity>> = _liburuak

    /*
    Los Toast deben ejecutarse en el hilo principal de Android (UI Thread).
    Como estás en un hilo de trabajo, antes de mostrar el Toast hay que volver al hilo principal:
     */
    private suspend fun showToast(message: String) {
        withContext(Dispatchers.Main) {
            Toast.makeText(getApplication(), message, Toast.LENGTH_SHORT).show()
        }
    }

    //Aurrepopulazioa kargatu zerrenda
    // Aurrepopulazioa: liburuak datu-basean sartzen ditu
    fun prePopulate() {

        val liburuakPre = listOf(
            LiburuEntity(izenburua = "Mobby Dick", egilea = "Herman Melville", data = "1851"),
            LiburuEntity(izenburua = "Mobby Dick 2", egilea = "Herman Melville", data = "1851"),
            LiburuEntity(izenburua = "Mobby Dick 3", egilea = "Herman Melville", data = "1851"),
            LiburuEntity(izenburua = "Mobby Dick 4", egilea = "Herman Melville", data = "1851"),
            LiburuEntity(izenburua = "Mobby Dick 5", egilea = "Herman Melville", data = "1851")
        )

        viewModelScope.launch {
            try {
                // Liburu guztiak sartzen ditu
                dao.insertAll(liburuakPre)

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

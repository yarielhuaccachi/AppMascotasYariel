package com.example.apphuaccachiyariel.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.apphuaccachiyariel.data.local.AppDatabase
import com.example.apphuaccachiyariel.data.local.Mascota
import kotlinx.coroutines.launch

class MascotaViewModel(application: Application) : AndroidViewModel(application) {

    private val mascotaDao = AppDatabase.getDatabase(application).mascotaDao()

    val listaMascotas: LiveData<List<Mascota>> = mascotaDao.listarMascotas()

    fun insertarMascota(mascota: Mascota, onResultado: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val mascotaExistente = mascotaDao.buscarPorCodigo(mascota.codigo)

            if (mascotaExistente != null) {
                onResultado(false, "El codigo ya existe")
            } else {
                mascotaDao.insertarMascota(mascota)
                onResultado(true, "Mascota registrada correctamente")
            }
        }
    }
}
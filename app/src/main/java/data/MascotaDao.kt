package com.example.apphuaccachiyariel.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MascotaDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertarMascota(mascota: Mascota)

    @Query("SELECT * FROM tblyariel")
    fun listarMascotas(): LiveData<List<Mascota>>

    @Query("SELECT * FROM tblyariel WHERE codigo = :codigo LIMIT 1")
    suspend fun buscarPorCodigo(codigo: String): Mascota?
}
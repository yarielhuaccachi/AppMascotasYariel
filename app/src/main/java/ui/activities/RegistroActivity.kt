package com.example.apphuaccachiyariel.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.apphuaccachiyariel.data.local.Mascota
import com.example.apphuaccachiyariel.databinding.ActivityRegistroBinding
import com.example.apphuaccachiyariel.viewmodel.MascotaViewModel

class RegistroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistroBinding
    private val viewModel: MascotaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegistroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGuardar.setOnClickListener {
            guardarMascota()
        }

        binding.btnIngresar.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }

    private fun guardarMascota() {
        val codigo = binding.etCodigo.text.toString().trim()
        val nombre = binding.etNombre.text.toString().trim()
        val tipo = binding.etTipo.text.toString().trim()
        val edadTexto = binding.etEdad.text.toString().trim()

        if (codigo.isEmpty() || nombre.isEmpty() || tipo.isEmpty() || edadTexto.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadTexto.toIntOrNull()
        if (edad == null || edad <= 0) {
            Toast.makeText(this, "La edad debe ser mayor a 0", Toast.LENGTH_SHORT).show()
            return
        }

        val mascota = Mascota(codigo, nombre, tipo, edad)

        viewModel.insertarMascota(mascota) { ok, mensaje ->
            runOnUiThread {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
                if (ok) {
                    limpiarCampos()
                }
            }
        }
    }

    private fun limpiarCampos() {
        binding.etCodigo.setText("")
        binding.etNombre.setText("")
        binding.etTipo.setText("")
        binding.etEdad.setText("")
        binding.etCodigo.requestFocus()
    }
}
package com.example.apphuaccachiyariel.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.apphuaccachiyariel.R
import com.example.apphuaccachiyariel.databinding.ActivityHomeBinding
import com.example.apphuaccachiyariel.ui.fragments.ApiFragment
import com.example.apphuaccachiyariel.ui.fragments.MascotasFragment

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, ApiFragment())
            .commit()

        binding.bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_api -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, ApiFragment())
                        .commit()
                    true
                }

                R.id.menu_mascotas -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, MascotasFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
    }
}
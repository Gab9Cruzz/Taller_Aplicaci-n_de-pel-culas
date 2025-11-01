package com.example.listapeliculastareas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAccion = findViewById<Button>(R.id.btnAccion)
        val btnComedia = findViewById<Button>(R.id.btnComedia)
        val btnTerror = findViewById<Button>(R.id.btnTerror)

        btnAccion.setOnClickListener {
            abrirPeliculas("Acción")
        }

        btnComedia.setOnClickListener {
            abrirPeliculas("Comedia")
        }

        btnTerror.setOnClickListener {
            abrirPeliculas("Terror")
        }
    }

    private fun abrirPeliculas(genero: String) {
        val intent = Intent(this, PeliculasActivity::class.java)
        intent.putExtra("GENERO", genero)
        startActivity(intent)
    }
}
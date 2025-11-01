package com.example.listapeliculastareas

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PeliculasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_peliculas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var genero = intent.getStringExtra("GENERO") ?: "Películas"
        
        var tvTitulo: TextView = findViewById<TextView>(R.id.tvTitulo)
        tvTitulo.text = "Películas de $genero"

        var peliculas = obtenerPeliculasPorGenero(genero)

        var rvPeliculas: RecyclerView = findViewById<RecyclerView>(R.id.rvPeliculas)
        rvPeliculas.layoutManager = LinearLayoutManager(this)
        val adapter: PeliculaAdapter = PeliculaAdapter(peliculas, this)
        rvPeliculas.adapter = adapter
    }

    private fun obtenerPeliculasPorGenero(genero: String): List<Pelicula> {
        return when (genero) {
            "Acción" -> listOf(
                Pelicula("Rápidos y Furiosos", "https://es.web.img3.acsta.net/pictures/14/04/25/11/01/221261.jpg"),
                Pelicula("Misión Imposible", "https://es.web.img3.acsta.net/pictures/18/05/23/11/47/5274268.jpg"),
                Pelicula("John Wick", "https://es.web.img3.acsta.net/pictures/14/10/01/14/18/135831.jpg")
            )
            "Comedia" -> listOf(
                Pelicula("Mi Pobre Angelito", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS2HmRGH0uI1ozyMdRVdklIt5-CWcDhKlDbxQ&s"),
                Pelicula("Chiquito Pero Peligroso", "https://m.media-amazon.com/images/M/MV5BMTI0NTA3MjI3NV5BMl5BanBnXkFtZTcwNTI1ODYzMQ@@._V1_FMjpg_UX1000_.jpg"),
                Pelicula("Una Esposa de Mentira", "https://m.media-amazon.com/images/M/MV5BMjZmMWQ3OGEtZjllNC00OTNjLWFhNmMtZTM2MWE3ZjViODhkXkEyXkFqcGc@._V1_.jpg")
            )
            "Terror" -> listOf(
                Pelicula("El Conjuro", "https://m.media-amazon.com/images/M/MV5BYWQyNTQwNTAtZDE2Yy00NjlhLWE4N2YtYjBkYTM4ZmM3ZDk0XkEyXkFqcGc@._V1_.jpg"),
                Pelicula("Anabelle", "https://m.media-amazon.com/images/M/MV5BNjkyMDU5ZWQtZDhkOC00ZWFjLWIyM2MtZWFhMDUzNjdlNzU2XkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg"),
                Pelicula("El Exorcista", "https://m.media-amazon.com/images/M/MV5BZDcyZjIzZmYtZGQ5OS00ODc2LTkzN2EtNjlmMjI2NWMxYzljXkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg")
            )
            else -> emptyList()
        }
    }
}

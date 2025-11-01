package com.example.listapeliculastareas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PeliculaAdapter(val peliculas: List<Pelicula>, val activity: PeliculasActivity):
    RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PeliculaViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_pelicula, parent, false)
        return PeliculaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PeliculaViewHolder,
        position: Int
    ) {
        val pelicula: Pelicula = peliculas[position]
        holder.tvPelicula.text = pelicula.nombre
        Glide.with(activity).load(pelicula.imagen).
                into(holder.imgPelicula)
    }

    override fun getItemCount(): Int {
        return peliculas.size
    }

    class PeliculaViewHolder(view: View): RecyclerView.ViewHolder(view){
        val imgPelicula: ImageView = view.findViewById(R.id.imgPelicula)
        val tvPelicula: TextView = view.findViewById(R.id.tvPelicula)
    }
}

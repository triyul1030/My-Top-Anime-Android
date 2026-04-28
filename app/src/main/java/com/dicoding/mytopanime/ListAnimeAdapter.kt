package com.dicoding.mytopanime

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions

class ListAnimeAdapter (private val listAnime: ArrayList<Anime>): RecyclerView.Adapter<ListAnimeAdapter.ListViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.anime_row, parent, false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listAnime.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val anime = listAnime[position]

        Glide.with(holder.itemView.context)
            .load(anime.poster)
            .apply(RequestOptions().override(60, 60))
            .into(holder.imgPoster)

        holder.tvName.text = anime.name
        holder.tvSinopsis.text = anime.sinopsis

        holder.itemView.setOnClickListener{
            val intent = Intent(it.context, AnimeInfoActivity::class.java)
            intent.putExtra("ANIME_NAME", anime.name)
            intent.putExtra("ANIME_SINOPSIS", anime.sinopsis)
            intent.putExtra("ANIME_POSTER", anime.poster)
            intent.putExtra("ANIME_GENRE", anime.genre)
            it.context.startActivity(intent)
        }
    }

    inner class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvName: TextView = itemView.findViewById(R.id.tv_anime_name)
        var tvSinopsis: TextView = itemView.findViewById(R.id.tv_anime_detail)
        var imgPoster: ImageView = itemView.findViewById(R.id.img_anime_poster)
    }

}
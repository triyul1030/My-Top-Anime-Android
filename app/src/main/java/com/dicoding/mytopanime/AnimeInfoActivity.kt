package com.dicoding.mytopanime

import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.dicoding.mytopanime.R.menu

class AnimeInfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_anime_info)

        val ivPoster : ImageView = findViewById(R.id.iv_anime_poster)
        val tvName : TextView = findViewById(R.id.tv_anime_name)
        val tvGenre : TextView = findViewById(R.id.tv_anime_genre)
        val tvSinopsis : TextView = findViewById(R.id.tv_anime_sinopsis)

        val posterAccepted = intent.getIntExtra("ANIME_POSTER", 0)
        val nameAccepted = intent.getStringExtra("ANIME_NAME")
        val genreAccepted = intent.getStringExtra("ANIME_GENRE")
        val sinopsisAccepted = intent.getStringExtra("ANIME_SINOPSIS")

        ivPoster.setImageResource(posterAccepted)
        tvName.text = nameAccepted
        tvGenre.text = genreAccepted
        tvSinopsis.text = sinopsisAccepted

        supportActionBar?.title = "Informasi Anime"

        actionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        Toast.makeText(this, "Informasi Anime", Toast.LENGTH_SHORT).show()

        val shareButton: ImageButton = findViewById(R.id.action_share)
        shareButton.setOnClickListener {
            val shareIntent = Intent()
            shareIntent.action = Intent.ACTION_SEND
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Tonton Anime: $nameAccepted.\nGenre: $genreAccepted.\nSinopsis: $sinopsisAccepted")
            startActivity(Intent.createChooser(shareIntent, "Bagikan Melalui"))
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId){
            android.R.id.home ->{
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}
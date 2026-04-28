package com.dicoding.mytopanime

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvAnime: RecyclerView
    private var list: ArrayList<Anime> = arrayListOf()
    private var newTitle: String = "Daftar Anime"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        rvAnime = findViewById(R.id.rv_anime_list)
        rvAnime.setHasFixedSize(true)

        list.addAll(AnimeData.listData)

        showRecyclerList()

        Toast.makeText(this, "MyTopAnime", Toast.LENGTH_SHORT).show()

        supportActionBar?.title = newTitle
    }

    private fun showRecyclerList (){
        rvAnime.layoutManager = LinearLayoutManager(this)
        val listAnimeAdapter = ListAnimeAdapter(list)
        rvAnime.adapter = listAnimeAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.action_about, menu)

        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.item_action_account -> {
                val profileIntent = Intent(this@MainActivity, AboutProfileActivity::class.java)

                startActivity(profileIntent)
            }
        }

        return super.onOptionsItemSelected(item)
    }
}
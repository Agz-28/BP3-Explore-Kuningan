package com.tugasakhir.explorekuningan

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.appbar.CollapsingToolbarLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val collapsingToolbar: CollapsingToolbarLayout = findViewById(R.id.collapsing_toolbar)
        val imgDetail: ImageView = findViewById(R.id.img_detail_photo)
        val tvName: TextView = findViewById(R.id.tv_detail_name)
        val tvCategory: TextView = findViewById(R.id.tv_detail_category)
        val tvDescription: TextView = findViewById(R.id.tv_detail_description)
        val btnMaps: Button = findViewById(R.id.btn_open_maps)

        // Inisialisasi komponen tambahan
        val imgSecondary: ImageView = findViewById(R.id.img_detail_secondary)
        val tvDescSecondary: TextView = findViewById(R.id.tv_detail_description_secondary)
        val cardSecondary: View = findViewById(R.id.card_secondary)

        val fabFavorite: FloatingActionButton = findViewById(R.id.fab_favorite)
        val favManager = FavoriteManager(this)

        val dataWisata = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("EXTRA_WISATA", Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Wisata>("EXTRA_WISATA")
        }

        if (dataWisata != null) {
            imgDetail.setImageResource(dataWisata.imageRes)
            tvName.text = dataWisata.name
            tvCategory.text = dataWisata.category
            tvDescription.text = dataWisata.fullDescription
            collapsingToolbar.title = dataWisata.name

            // Logika menampilkan konten tambahan jika tersedia
            if (dataWisata.secondaryImageRes != 0) {
                imgSecondary.setImageResource(dataWisata.secondaryImageRes)
                cardSecondary.visibility = View.VISIBLE
            }
            if (dataWisata.secondaryDescription.isNotEmpty()) {
                tvDescSecondary.text = dataWisata.secondaryDescription
                tvDescSecondary.visibility = View.VISIBLE
            }

            var isFavorite = favManager.isFavorite(dataWisata.name)
            updateFabIcon(fabFavorite, isFavorite)

            fabFavorite.setOnClickListener {
                isFavorite = !isFavorite
                favManager.setFavorite(dataWisata.name, isFavorite)
                updateFabIcon(fabFavorite, isFavorite)
                val message = if (isFavorite) "Ditambahkan ke Favorit" else "Dihapus dari Favorit"
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }
        }

        btnMaps.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=${dataWisata?.name}, Kuningan, Jawa Barat")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/${dataWisata?.name}+Kuningan"))
                startActivity(webIntent)
            }
        }
    }

    private fun updateFabIcon(fab: FloatingActionButton, isFav: Boolean) {
        if (isFav) {
            fab.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            fab.setImageResource(android.R.drawable.btn_star_big_off)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}

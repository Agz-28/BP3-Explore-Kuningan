package com.tugasakhir.explorekuningan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoriteFragment : Fragment() {
    private lateinit var rvFav: RecyclerView
    private val listFav = ArrayList<Wisata>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_favorite, container, false)
        rvFav = view.findViewById(R.id.rv_favorite) // Pastikan ID di XML sama
        return view
    }

    override fun onResume() {
        super.onResume()
        showFavoriteList()
    }

    private fun showFavoriteList() {
        val favManager = FavoriteManager(requireContext())
        val allFavNames = favManager.getAllFavorites()

        // Filter data asli berdasarkan nama yang ada di SharedPreferences
        listFav.clear()
        val dataAsli = WisataData.listData
        for (wisata in dataAsli) {
            if (allFavNames.contains(wisata.name)) {
                listFav.add(wisata)
            }
        }

        rvFav.layoutManager = LinearLayoutManager(context)

        // Membuat adapter dan menyambungkannya dengan RecyclerView
        val adapter = ListWisataAdapter(listFav)
        rvFav.adapter = adapter

        // Memasukkan logic klik agar bisa pindah ke DetailActivity
        adapter.setOnItemClickCallback(object : ListWisataAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Wisata) {
                val intentToDetail = Intent(context, DetailActivity::class.java)
                intentToDetail.putExtra("EXTRA_WISATA", data)
                startActivity(intentToDetail)
            }
        })
    }
}
package com.tugasakhir.explorekuningan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListFragment : Fragment() {

    private lateinit var rvWisata: RecyclerView
    private lateinit var listWisataAdapter: ListWisataAdapter
    private val list = ArrayList<Wisata>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Menghubungkan layout fragment_list
        val view = inflater.inflate(R.layout.fragment_list, container, false)

        // Inisialisasi RecyclerView
        rvWisata = view.findViewById(R.id.rv_wisata)
        rvWisata.setHasFixedSize(true)

        list.clear() // Bersihkan list agar tidak duplikat saat pindah tab
        list.addAll(WisataData.listData)

        showRecyclerList()

        // Inisialisasi Search
        val searchView: SearchView = view.findViewById(R.id.sv_wisata)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }
        })

        return view
    }

    private fun showRecyclerList() {
        rvWisata.layoutManager = LinearLayoutManager(context)
        listWisataAdapter = ListWisataAdapter(list)
        rvWisata.adapter = listWisataAdapter

        listWisataAdapter.setOnItemClickCallback(object : ListWisataAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Wisata) {
                val intentToDetail = Intent(context, DetailActivity::class.java)
                intentToDetail.putExtra("EXTRA_WISATA", data)
                startActivity(intentToDetail)
            }
        })
    }

    private fun filterList(query: String?) {
        val filteredList = ArrayList<Wisata>()
        for (item in list) {
            if (item.name.lowercase().contains(query?.lowercase() ?: "")) {
                filteredList.add(item)
            }
        }
        listWisataAdapter.filterList(filteredList)
    }
}
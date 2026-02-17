package com.tugasakhir.explorekuningan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ListWisataAdapter(private var listWisata: ArrayList<Wisata>) : RecyclerView.Adapter<ListWisataAdapter.ListViewHolder>() {

    fun filterList(filteredList: ArrayList<Wisata>) {
        this.listWisata = filteredList
        notifyDataSetChanged()
    }

    // Listener untuk menangani klik pada item
    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Wisata)
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_item_photo)
        val tvName: TextView = itemView.findViewById(R.id.tv_item_name)
        val tvCategory: TextView = itemView.findViewById(R.id.tv_item_category)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_item_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_list_wisata, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (name, category, shortDescription, _, imageRes) = listWisata[position]
        holder.imgPhoto.setImageResource(imageRes)
        holder.tvName.text = name
        holder.tvCategory.text = category
        holder.tvDescription.text = shortDescription

        // Mengatur aksi ketika item diklik
        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listWisata[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listWisata.size
}
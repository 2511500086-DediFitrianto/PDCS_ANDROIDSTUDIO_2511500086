package com.gachorr.wisata.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gachorr.wisata.R
import com.gachorr.wisata.model.Kategori

class KategoriAdapter(
    private val listKategori: MutableList<Kategori>,
    private val onEditClick: (Kategori) -> Unit,
    private val onHapusClick: (Kategori) -> Unit
) : RecyclerView.Adapter<KategoriAdapter.KategoriViewHolder>() {

    class KategoriViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaKategori)
        val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsiKategori)
        val btnEdit: View = itemView.findViewById(R.id.btnEditKategori)
        val btnHapus: View = itemView.findViewById(R.id.btnHapusKategori)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KategoriViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kategori, parent, false)
        return KategoriViewHolder(view)
    }

    override fun onBindViewHolder(holder: KategoriViewHolder, position: Int) {
        val item = listKategori[position]
        holder.tvNama.text = item.namaKategori
        holder.tvDeskripsi.text = item.deskripsi ?: "-"

        holder.btnEdit.setOnClickListener { onEditClick(item) }
        holder.btnHapus.setOnClickListener { onHapusClick(item) }
    }

    override fun getItemCount(): Int = listKategori.size

    fun updateData(newList: List<Kategori>) {
        listKategori.clear()
        listKategori.addAll(newList)
        notifyDataSetChanged()
    }
}
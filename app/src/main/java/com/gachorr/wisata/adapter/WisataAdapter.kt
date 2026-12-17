package com.gachorr.wisata.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gachorr.wisata.R
import com.gachorr.wisata.model.Wisata
import java.text.NumberFormat
import java.util.Locale

class WisataAdapter(
    private val listWisata: MutableList<Wisata>,
    private val onEditClick: (Wisata) -> Unit,
    private val onHapusClick: (Wisata) -> Unit
) : RecyclerView.Adapter<WisataAdapter.WisataViewHolder>() {

    class WisataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvKode: TextView = itemView.findViewById(R.id.tvKodeWisata)
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaWisata)
        val tvLokasi: TextView = itemView.findViewById(R.id.tvLokasiWisata)
        val tvHarga: TextView = itemView.findViewById(R.id.tvHargaWisata)
        val btnEdit: View = itemView.findViewById(R.id.btnEdit)
        val btnHapus: View = itemView.findViewById(R.id.btnHapus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WisataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wisata, parent, false)
        return WisataViewHolder(view)
    }

    override fun onBindViewHolder(holder: WisataViewHolder, position: Int) {
        val item = listWisata[position]
        holder.tvKode.text = item.kodeWisata ?: "-"
        holder.tvNama.text = item.namaWisata
        holder.tvLokasi.text = item.lokasi ?: "-"

        val hargaAngka = item.hargaTiket?.trim()?.toDoubleOrNull()?.toLong() ?: 0L
        val formatRupiah = NumberFormat.getNumberInstance(Locale("id", "ID")).format(hargaAngka)
        holder.tvHarga.text = "Rp $formatRupiah"

        holder.btnEdit.setOnClickListener { onEditClick(item) }
        holder.btnHapus.setOnClickListener { onHapusClick(item) }
    }

    override fun getItemCount(): Int = listWisata.size

    fun updateData(newList: List<Wisata>) {
        listWisata.clear()
        listWisata.addAll(newList)
        notifyDataSetChanged()
    }
}
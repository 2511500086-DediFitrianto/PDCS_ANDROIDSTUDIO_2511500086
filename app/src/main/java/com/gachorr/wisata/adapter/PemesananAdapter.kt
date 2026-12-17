package com.gachorr.wisata.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gachorr.wisata.R
import com.gachorr.wisata.model.Pemesanan
import java.text.NumberFormat
import java.util.Locale

class PemesananAdapter(
    private val listPemesanan: MutableList<Pemesanan>,
    private val onEditClick: (Pemesanan) -> Unit,
    private val onHapusClick: (Pemesanan) -> Unit
) : RecyclerView.Adapter<PemesananAdapter.PemesananViewHolder>() {

    class PemesananViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvKode: TextView = itemView.findViewById(R.id.tvKodePemesanan)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatusPemesanan)
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaPengunjung)
        val tvInfo: TextView = itemView.findViewById(R.id.tvInfoPemesanan)
        val tvTotal: TextView = itemView.findViewById(R.id.tvTotalHarga)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEditPemesanan)
        val btnHapus: ImageButton = itemView.findViewById(R.id.btnHapusPemesanan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PemesananViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pemesanan, parent, false)
        return PemesananViewHolder(view)
    }

    override fun onBindViewHolder(holder: PemesananViewHolder, position: Int) {
        val item = listPemesanan[position]
        holder.tvKode.text = item.kodePemesanan ?: "-"
        holder.tvStatus.text = (item.statusPemesanan ?: "menunggu").uppercase(Locale.getDefault())
        holder.tvNama.text = item.namaPengunjung
        holder.tvInfo.text = "Tgl: ${item.tanggalKunjungan ?: "-"} • ${item.jumlahTiket ?: "0"} Tiket"

        val hargaAngka = item.totalHarga?.trim()?.toDoubleOrNull()?.toLong() ?: 0L
        val formatRupiah = NumberFormat.getNumberInstance(Locale("id", "ID")).format(hargaAngka)
        holder.tvTotal.text = "Total: Rp $formatRupiah"

        holder.btnEdit.setOnClickListener { onEditClick(item) }
        holder.btnHapus.setOnClickListener { onHapusClick(item) }
    }

    override fun getItemCount(): Int = listPemesanan.size

    fun updateData(newList: List<Pemesanan>) {
        listPemesanan.clear()
        listPemesanan.addAll(newList)
        notifyDataSetChanged()
    }
}
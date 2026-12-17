package com.gachorr.wisata.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Pemesanan(
    @SerializedName("id_pemesanan") val idPemesanan: String,
    @SerializedName("id_wisata") val idWisata: String?,
    @SerializedName("kode_pemesanan") val kodePemesanan: String?,
    @SerializedName("nama_pengunjung") val namaPengunjung: String,
    @SerializedName("tanggal_kunjungan") val tanggalKunjungan: String?,
    @SerializedName("jumlah_tiket") val jumlahTiket: String?,
    @SerializedName("total_harga") val totalHarga: String?,
    @SerializedName("status_pemesanan") val statusPemesanan: String?,
    @SerializedName("nama_wisata") val namaWisata: String?
) : Serializable

data class PemesananListData(
    val items: List<Pemesanan>?
)

data class PemesananListResponse(
    val status: Boolean,
    val message: String,
    val data: PemesananListData?
)
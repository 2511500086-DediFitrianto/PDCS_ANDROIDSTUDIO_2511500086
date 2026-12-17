package com.gachorr.wisata.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Wisata(
    @SerializedName("id_wisata") val idWisata: String,
    @SerializedName("id_kategori") val idKategori: String?,
    @SerializedName("kode_wisata") val kodeWisata: String?,
    @SerializedName("nama_wisata") val namaWisata: String,
    val lokasi: String?,
    val deskripsi: String?,
    @SerializedName("harga_tiket") val hargaTiket: String?
) : Serializable

data class WisataResponse(
    val status: Boolean,
    val message: String,
    val data: List<Wisata>?
)

data class WisataDetailResponse(
    val status: Boolean,
    val message: String,
    val data: Wisata?
)

data class WisataPostResponse(
    val status: Boolean,
    val message: String
)
package com.gachorr.wisata.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Kategori(
    @SerializedName("id_kategori") val idKategori: String,
    @SerializedName("nama_kategori") val namaKategori: String,
    val deskripsi: String?
) : Serializable

data class KategoriListData(
    val items: List<Kategori>?
)

data class KategoriListResponse(
    val status: Boolean,
    val message: String,
    val data: KategoriListData?
)
package com.gachorr.wisata.api

import com.gachorr.wisata.model.KategoriListResponse
import com.gachorr.wisata.model.PemesananListResponse
import com.gachorr.wisata.model.WisataDetailResponse
import com.gachorr.wisata.model.WisataPostResponse
import com.gachorr.wisata.model.WisataResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ApiInterface {

    // ================= WISATA =================
    @GET("wisata.php")
    suspend fun getDaftarWisata(): Response<WisataResponse>

    @GET("wisata.php")
    suspend fun searchWisata(@Query("search") keyword: String): Response<WisataResponse>

    @GET("wisata.php")
    suspend fun getDetailWisata(@Query("id") id: String): Response<WisataDetailResponse>

    @POST("wisata.php")
    suspend fun addWisata(@Body body: JsonObject): Response<WisataPostResponse>

    @PUT("wisata.php")
    suspend fun updateWisata(
        @Query("id") id: String,
        @Body body: Map<String, String>
    ): Response<WisataPostResponse>

    @DELETE("wisata.php")
    suspend fun deleteWisata(@Query("id") id: String): Response<WisataPostResponse>

    // ================= KATEGORI =================
    @GET("kategori.php")
    suspend fun getDaftarKategori(
        @Query("search") search: String = "",
        @Query("limit") limit: Int = 100
    ): Response<KategoriListResponse>

    @POST("kategori.php")
    suspend fun addKategori(@Body body: Map<String, String>): Response<WisataPostResponse>

    @PUT("kategori.php")
    suspend fun updateKategori(
        @Query("id") id: String,
        @Body body: Map<String, String>
    ): Response<WisataPostResponse>

    @DELETE("kategori.php")
    suspend fun deleteKategori(@Query("id") id: String): Response<WisataPostResponse>

    // ================= PEMESANAN =================
    @GET("pemesanan.php")
    suspend fun getDaftarPemesanan(
        @Query("search") search: String = "",
        @Query("limit") limit: Int = 100
    ): Response<PemesananListResponse>

    @POST("pemesanan.php")
    suspend fun addPemesanan(@Body body: JsonObject): Response<WisataPostResponse>

    @PUT("pemesanan.php")
    suspend fun updatePemesanan(
        @Query("id") id: String,
        @Body body: JsonObject
    ): Response<WisataPostResponse>

    @DELETE("pemesanan.php")
    suspend fun deletePemesanan(@Query("id") id: String): Response<WisataPostResponse>
}
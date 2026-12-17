package com.gachorr.wisata

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Kategori
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.gson.JsonObject
import kotlinx.coroutines.launch
import org.json.JSONObject

class TambahWisataActivity : AppCompatActivity() {

    private var listKategori = listOf<Kategori>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_wisata)

        val spinnerKategori: Spinner = findViewById(R.id.spinnerKategoriWisata)
        val etKode: TextInputEditText = findViewById(R.id.etKodeWisata)
        val etNama: TextInputEditText = findViewById(R.id.etNamaWisata)
        val etLokasi: TextInputEditText = findViewById(R.id.etLokasiWisata)
        val etHarga: TextInputEditText = findViewById(R.id.etHargaWisata)
        val etDeskripsi: TextInputEditText = findViewById(R.id.etDeskripsiWisata)
        val btnSimpan: MaterialButton = findViewById(R.id.btnSimpan)
        val btnBatal: MaterialButton = findViewById(R.id.btnBatal)

        lifecycleScope.launch {
            try {
                val res = ApiConfig.getApiService().getDaftarKategori()
                if (res.isSuccessful && res.body()?.status == true) {
                    listKategori = res.body()?.data?.items ?: emptyList()
                    spinnerKategori.adapter = ArrayAdapter(
                        this@TambahWisataActivity,
                        android.R.layout.simple_spinner_dropdown_item,
                        listKategori.map { "${it.idKategori} - ${it.namaKategori}" }
                    )
                }
            } catch (e: Exception) {
                Toast.makeText(this@TambahWisataActivity, "Gagal muat kategori: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        btnSimpan.setOnClickListener {
            val kode = etKode.text.toString().trim()
            val nama = etNama.text.toString().trim()
            val lokasi = etLokasi.text.toString().trim()
            val harga = etHarga.text.toString().trim().toIntOrNull() ?: 0
            val deskripsi = etDeskripsi.text.toString().trim()

            if (kode.isEmpty() || nama.isEmpty() || lokasi.isEmpty() || harga <= 0) {
                Toast.makeText(this, "Kode, nama, lokasi, dan harga wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (listKategori.isEmpty()) {
                Toast.makeText(this, "Data kategori kosong! Tambahkan kategori terlebih dahulu.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val idKategoriTerpilih = listKategori[spinnerKategori.selectedItemPosition].idKategori.toIntOrNull() ?: 1

            val body = JsonObject().apply {
                addProperty("id_kategori", idKategoriTerpilih)
                addProperty("kode_wisata", kode)
                addProperty("nama_wisata", nama)
                addProperty("lokasi", lokasi)
                addProperty("harga_tiket", harga)
                addProperty("deskripsi", deskripsi)
            }

            lifecycleScope.launch {
                try {
                    val response = ApiConfig.getApiService().addWisata(body)
                    if (response.isSuccessful && response.body()?.status == true) {
                        Toast.makeText(this@TambahWisataActivity, "Wisata berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        val errJson = response.errorBody()?.string()
                        val serverMsg = try {
                            JSONObject(errJson ?: "").optString("message", "Gagal menyimpan (${response.code()})")
                        } catch (_: Exception) {
                            response.body()?.message ?: "Gagal menyimpan (${response.code()})"
                        }
                        Toast.makeText(this@TambahWisataActivity, serverMsg, Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@TambahWisataActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }

        btnBatal.setOnClickListener { finish() }
    }
}
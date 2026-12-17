package com.gachorr.wisata

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Wisata
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class EditWisataActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_wisata)

        val etKode: TextInputEditText = findViewById(R.id.etKodeWisata)
        val etNama: TextInputEditText = findViewById(R.id.etNamaWisata)
        val etLokasi: TextInputEditText = findViewById(R.id.etLokasiWisata)
        val etHarga: TextInputEditText = findViewById(R.id.etHargaWisata)
        val etDeskripsi: TextInputEditText = findViewById(R.id.etDeskripsiWisata)
        val btnUpdate: MaterialButton = findViewById(R.id.btnUpdate)
        val btnBatal: MaterialButton = findViewById(R.id.btnBatal)

        val wisata = intent.getSerializableExtra("DATA_WISATA") as? Wisata
        wisata?.let {
            etKode.setText(it.kodeWisata)
            etNama.setText(it.namaWisata)
            etLokasi.setText(it.lokasi)
            etHarga.setText(it.hargaTiket)
            etDeskripsi.setText(it.deskripsi ?: "")
        }

        btnUpdate.setOnClickListener {
            val idWisata = wisata?.idWisata ?: return@setOnClickListener
            val kodeBaru = etKode.text.toString().trim()
            val namaBaru = etNama.text.toString().trim()
            val lokasiBaru = etLokasi.text.toString().trim()
            val hargaBaru = etHarga.text.toString().trim()
            val deskripsiBaru = etDeskripsi.text.toString().trim()

            if (namaBaru.isEmpty() || lokasiBaru.isEmpty() || hargaBaru.isEmpty()) {
                Toast.makeText(this, "Data tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val body = mapOf(
                "id_wisata" to idWisata,
                "kode_wisata" to kodeBaru,
                "nama_wisata" to namaBaru,
                "lokasi" to lokasiBaru,
                "harga_tiket" to hargaBaru,
                "deskripsi" to deskripsiBaru,
                "id_kategori" to (wisata.idKategori ?: "1")
            )

            lifecycleScope.launch {
                try {
                    val response = ApiConfig.getApiService().updateWisata(idWisata, body)
                    if (response.isSuccessful && response.body()?.status == true) {
                        Toast.makeText(this@EditWisataActivity, "Data berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@EditWisataActivity, response.body()?.message ?: "Gagal memperbarui", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@EditWisataActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnBatal.setOnClickListener { finish() }
    }
}
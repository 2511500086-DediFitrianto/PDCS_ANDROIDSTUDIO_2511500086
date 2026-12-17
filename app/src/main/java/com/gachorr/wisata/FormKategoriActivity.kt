package com.gachorr.wisata

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Kategori
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class FormKategoriActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_kategori)

        val tvJudul: TextView = findViewById(R.id.tvJudulFormKategori)
        val etNama: TextInputEditText = findViewById(R.id.etNamaKategori)
        val etDeskripsi: TextInputEditText = findViewById(R.id.etDeskripsiKategori)
        val btnSimpan: MaterialButton = findViewById(R.id.btnSimpanKategori)

        val kategoriEdit = intent.getSerializableExtra("DATA_KATEGORI") as? Kategori
        if (kategoriEdit != null) {
            tvJudul.text = "Edit Kategori"
            btnSimpan.text = "Simpan Perubahan"
            etNama.setText(kategoriEdit.namaKategori)
            etDeskripsi.setText(kategoriEdit.deskripsi ?: "")
        }

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val deskripsi = etDeskripsi.text.toString().trim()

            if (nama.isEmpty()) {
                Toast.makeText(this, "Nama kategori wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val body = mapOf("nama_kategori" to nama, "deskripsi" to deskripsi)

            lifecycleScope.launch {
                try {
                    val response = if (kategoriEdit == null) {
                        ApiConfig.getApiService().addKategori(body)
                    } else {
                        ApiConfig.getApiService().updateKategori(kategoriEdit.idKategori, body)
                    }

                    if (response.isSuccessful && response.body()?.status == true) {
                        Toast.makeText(this@FormKategoriActivity, "Berhasil disimpan!", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@FormKategoriActivity, response.body()?.message ?: "Gagal menyimpan", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@FormKategoriActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        findViewById<MaterialButton>(R.id.btnBatalKategori).setOnClickListener { finish() }
    }
}
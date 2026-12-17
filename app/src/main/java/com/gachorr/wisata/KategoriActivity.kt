package com.gachorr.wisata

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.gachorr.wisata.adapter.KategoriAdapter
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Kategori
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class KategoriActivity : AppCompatActivity() {

    private lateinit var rvKategori: RecyclerView
    private lateinit var adapter: KategoriAdapter
    private lateinit var etSearch: EditText
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kategori)

        rvKategori = findViewById(R.id.rvKategori)
        etSearch = findViewById(R.id.etSearchKategori)
        progressBar = findViewById(R.id.progressBarKategori)

        rvKategori.layoutManager = LinearLayoutManager(this)
        adapter = KategoriAdapter(
            mutableListOf(),
            onEditClick = { kategori ->
                val intent = Intent(this, FormKategoriActivity::class.java)
                intent.putExtra("DATA_KATEGORI", kategori)
                startActivity(intent)
            },
            onHapusClick = { kategori ->
                konfirmasiHapus(kategori)
            }
        )
        rvKategori.adapter = adapter

        findViewById<MaterialButton>(R.id.btnTambahKategori).setOnClickListener {
            startActivity(Intent(this, FormKategoriActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnCariKategori).setOnClickListener {
            loadData(etSearch.text.toString().trim())
        }

        findViewById<MaterialButton>(R.id.btnResetKategori).setOnClickListener {
            etSearch.text.clear()
            loadData("")
        }

        setupBottomNav()
    }

    override fun onResume() {
        super.onResume()
        loadData(etSearch.text.toString().trim())
    }

    private fun loadData(keyword: String) {
        progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val res = ApiConfig.getApiService().getDaftarKategori(search = keyword)
                if (res.isSuccessful && res.body()?.status == true) {
                    adapter.updateData(res.body()?.data?.items ?: emptyList())
                } else {
                    adapter.updateData(emptyList())
                }
            } catch (e: Exception) {
                Toast.makeText(this@KategoriActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }

    private fun konfirmasiHapus(kategori: Kategori) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Kategori")
            .setMessage("Yakin ingin menghapus kategori ${kategori.namaKategori}?")
            .setPositiveButton("Hapus") { _, _ -> hapusKategori(kategori.idKategori) }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun hapusKategori(id: String) {
        lifecycleScope.launch {
            try {
                val res = ApiConfig.getApiService().deleteKategori(id)
                if (res.isSuccessful && res.body()?.status == true) {
                    Toast.makeText(this@KategoriActivity, "Kategori dihapus", Toast.LENGTH_SHORT).show()
                    loadData(etSearch.text.toString().trim())
                } else {
                    Toast.makeText(this@KategoriActivity, "Gagal menghapus (mungkin masih dipakai wisata)", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@KategoriActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupBottomNav() {
        findViewById<TextView>(R.id.navWisata).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
        findViewById<TextView>(R.id.navKategori).setOnClickListener {
            loadData("")
        }
        findViewById<TextView>(R.id.navPemesanan).setOnClickListener {
            startActivity(Intent(this, PemesananActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
    }
}
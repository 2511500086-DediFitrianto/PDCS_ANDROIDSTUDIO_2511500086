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
import com.gachorr.wisata.adapter.WisataAdapter
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Wisata
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var rvWisata: RecyclerView
    private lateinit var adapter: WisataAdapter
    private lateinit var etSearch: EditText
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvWisata = findViewById(R.id.rvWisata)
        etSearch = findViewById(R.id.etSearch)
        progressBar = findViewById(R.id.progressBar)
        val btnTambah: MaterialButton = findViewById(R.id.btnTambah)
        val btnCari: MaterialButton = findViewById(R.id.btnCari)
        val btnReset: MaterialButton = findViewById(R.id.btnReset)

        rvWisata.layoutManager = LinearLayoutManager(this)
        adapter = WisataAdapter(
            mutableListOf(),
            onEditClick = { wisata ->
                val intent = Intent(this, EditWisataActivity::class.java)
                intent.putExtra("DATA_WISATA", wisata)
                startActivity(intent)
            },
            onHapusClick = { wisata ->
                konfirmasiHapus(wisata)
            }
        )
        rvWisata.adapter = adapter

        btnTambah.setOnClickListener {
            startActivity(Intent(this, TambahWisataActivity::class.java))
        }

        btnCari.setOnClickListener {
            val keyword = etSearch.text.toString().trim()
            if (keyword.isEmpty()) {
                loadDataWisata()
            } else {
                cariWisata(keyword)
            }
        }

        btnReset.setOnClickListener {
            etSearch.text.clear()
            loadDataWisata()
        }

        setupBottomNav()
    }

    override fun onResume() {
        super.onResume()
        loadDataWisata()
    }

    private fun loadDataWisata() {
        progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val response = ApiConfig.getApiService().getDaftarWisata()
                if (response.isSuccessful && response.body()?.status == true) {
                    val data = response.body()?.data ?: emptyList()
                    adapter.updateData(data)
                } else {
                    Toast.makeText(this@MainActivity, "Gagal memuat data wisata", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }

    private fun cariWisata(keyword: String) {
        progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val response = ApiConfig.getApiService().searchWisata(keyword)
                if (response.isSuccessful && response.body()?.status == true) {
                    val data = response.body()?.data ?: emptyList()
                    adapter.updateData(data)
                } else {
                    adapter.updateData(emptyList())
                    Toast.makeText(this@MainActivity, "Wisata tidak ditemukan", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }

    private fun konfirmasiHapus(wisata: Wisata) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Wisata")
            .setMessage("Yakin ingin menghapus ${wisata.namaWisata}?")
            .setPositiveButton("Hapus") { _, _ ->
                hapusWisata(wisata.idWisata)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun hapusWisata(idWisata: String) {
        lifecycleScope.launch {
            try {
                val response = ApiConfig.getApiService().deleteWisata(idWisata)
                if (response.isSuccessful && response.body()?.status == true) {
                    Toast.makeText(this@MainActivity, "Berhasil dihapus", Toast.LENGTH_SHORT).show()
                    loadDataWisata()
                } else {
                    Toast.makeText(this@MainActivity, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupBottomNav() {
        findViewById<TextView>(R.id.navWisata).setOnClickListener {
            loadDataWisata()
        }
        findViewById<TextView>(R.id.navKategori).setOnClickListener {
            startActivity(Intent(this, KategoriActivity::class.java))
            overridePendingTransition(0, 0)
        }
        findViewById<TextView>(R.id.navPemesanan).setOnClickListener {
            startActivity(Intent(this, PemesananActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }
}
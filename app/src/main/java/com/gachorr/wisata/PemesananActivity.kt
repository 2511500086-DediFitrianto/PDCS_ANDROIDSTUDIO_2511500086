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
import com.gachorr.wisata.adapter.PemesananAdapter
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Pemesanan
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class PemesananActivity : AppCompatActivity() {

    private lateinit var rvPemesanan: RecyclerView
    private lateinit var adapter: PemesananAdapter
    private lateinit var etSearch: EditText
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pemesanan)

        rvPemesanan = findViewById(R.id.rvPemesanan)
        etSearch = findViewById(R.id.etSearchPemesanan)
        progressBar = findViewById(R.id.progressBarPemesanan)

        rvPemesanan.layoutManager = LinearLayoutManager(this)
        adapter = PemesananAdapter(
            mutableListOf(),
            onEditClick = { pemesanan ->
                val intent = Intent(this, FormPemesananActivity::class.java)
                intent.putExtra("DATA_PEMESANAN", pemesanan)
                startActivity(intent)
            },
            onHapusClick = { pemesanan ->
                konfirmasiHapus(pemesanan)
            }
        )
        rvPemesanan.adapter = adapter

        findViewById<MaterialButton>(R.id.btnTambahPemesanan).setOnClickListener {
            startActivity(Intent(this, FormPemesananActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnCariPemesanan).setOnClickListener {
            loadData(etSearch.text.toString().trim())
        }

        findViewById<MaterialButton>(R.id.btnResetPemesanan).setOnClickListener {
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
                val res = ApiConfig.getApiService().getDaftarPemesanan(search = keyword)
                if (res.isSuccessful && res.body()?.status == true) {
                    adapter.updateData(res.body()?.data?.items ?: emptyList())
                } else {
                    adapter.updateData(emptyList())
                }
            } catch (e: Exception) {
                Toast.makeText(this@PemesananActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }

    private fun konfirmasiHapus(p: Pemesanan) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Pemesanan")
            .setMessage("Yakin ingin menghapus pesanan ${p.kodePemesanan ?: p.namaPengunjung}?")
            .setPositiveButton("Hapus") { _, _ -> hapusPemesanan(p.idPemesanan) }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun hapusPemesanan(id: String) {
        lifecycleScope.launch {
            try {
                val res = ApiConfig.getApiService().deletePemesanan(id)
                if (res.isSuccessful && res.body()?.status == true) {
                    Toast.makeText(this@PemesananActivity, "Pemesanan dihapus", Toast.LENGTH_SHORT).show()
                    loadData(etSearch.text.toString().trim())
                } else {
                    Toast.makeText(this@PemesananActivity, "Gagal menghapus pesanan", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@PemesananActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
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
            startActivity(Intent(this, KategoriActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
        findViewById<TextView>(R.id.navPemesanan).setOnClickListener {
            loadData("")
        }
    }
}
package com.gachorr.wisata

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.gachorr.wisata.api.ApiConfig
import com.gachorr.wisata.model.Pemesanan
import com.gachorr.wisata.model.Wisata
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.gson.JsonObject
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale

class FormPemesananActivity : AppCompatActivity() {

    private var listWisata = listOf<Wisata>()
    private val listStatus = listOf("menunggu", "dibayar", "selesai", "dibatalkan")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_pemesanan)

        val tvJudul: TextView = findViewById(R.id.tvJudulFormPemesanan)
        val spinnerWisata: Spinner = findViewById(R.id.spinnerWisata)
        val etKode: TextInputEditText = findViewById(R.id.etKodePemesanan)
        val etNama: TextInputEditText = findViewById(R.id.etNamaPengunjung)
        val etTanggal: TextInputEditText = findViewById(R.id.etTanggalKunjungan)
        val etJumlah: TextInputEditText = findViewById(R.id.etJumlahTiket)
        val spinnerStatus: Spinner = findViewById(R.id.spinnerStatusPemesanan)
        val tvTotal: TextView = findViewById(R.id.tvTotalHargaPreview)
        val btnSimpan: MaterialButton = findViewById(R.id.btnSimpanPemesanan)

        val pemesananEdit = intent.getSerializableExtra("DATA_PEMESANAN") as? Pemesanan

        spinnerStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listStatus)

        etTanggal.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, y, m, d ->
                    val tgl = String.format(Locale.US, "%04d-%02d-%02d", y, m + 1, d)
                    etTanggal.setText(tgl)
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        fun hitungTotal(): Long {
            val idx = spinnerWisata.selectedItemPosition
            val hargaSatuan = if (idx in listWisata.indices) {
                listWisata[idx].hargaTiket?.toDoubleOrNull()?.toLong() ?: 0L
            } else 0L
            val jml = etJumlah.text?.toString()?.trim()?.toLongOrNull() ?: 0L
            val total = hargaSatuan * jml
            val nf = NumberFormat.getInstance(Locale("id", "ID"))
            tvTotal.text = "Rp ${nf.format(total)}"
            return total
        }

        etJumlah.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { hitungTotal() }
            override fun afterTextChanged(s: Editable?) {}
        })

        spinnerWisata.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) { hitungTotal() }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        if (pemesananEdit != null) {
            tvJudul.text = "Edit Pemesanan"
            btnSimpan.text = "Simpan Perubahan"
            etKode.setText(pemesananEdit.kodePemesanan ?: "")
            etNama.setText(pemesananEdit.namaPengunjung)
            etTanggal.setText(pemesananEdit.tanggalKunjungan ?: "")
            etJumlah.setText(pemesananEdit.jumlahTiket ?: "1")
            val statusIdx = listStatus.indexOf(pemesananEdit.statusPemesanan ?: "menunggu")
            if (statusIdx >= 0) spinnerStatus.setSelection(statusIdx)
        } else {
            etKode.setText("INV${System.currentTimeMillis().toString().takeLast(5)}")
        }

        lifecycleScope.launch {
            try {
                val res = ApiConfig.getApiService().getDaftarWisata()
                if (res.isSuccessful && res.body()?.status == true) {
                    listWisata = res.body()?.data ?: emptyList()
                    spinnerWisata.adapter = ArrayAdapter(
                        this@FormPemesananActivity,
                        android.R.layout.simple_spinner_dropdown_item,
                        listWisata.map { it.namaWisata }
                    )
                    if (pemesananEdit != null) {
                        val wIdx = listWisata.indexOfFirst { it.idWisata == pemesananEdit.idWisata }
                        if (wIdx >= 0) spinnerWisata.setSelection(wIdx)
                    }
                    hitungTotal()
                }
            } catch (e: Exception) {
                Toast.makeText(this@FormPemesananActivity, "Gagal muat daftar wisata", Toast.LENGTH_SHORT).show()
            }
        }

        btnSimpan.setOnClickListener {
            if (listWisata.isEmpty()) {
                Toast.makeText(this, "Daftar wisata belum tersedia", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val kode = etKode.text?.toString()?.trim() ?: ""
            val nama = etNama.text?.toString()?.trim() ?: ""
            val tanggal = etTanggal.text?.toString()?.trim() ?: ""
            val jumlah = etJumlah.text?.toString()?.trim()?.toIntOrNull() ?: 0
            val total = hitungTotal()
            val idWisata = listWisata[spinnerWisata.selectedItemPosition].idWisata.toIntOrNull() ?: 0
            val status = listStatus[spinnerStatus.selectedItemPosition]

            if (kode.isEmpty() || nama.isEmpty() || tanggal.isEmpty() || jumlah <= 0) {
                Toast.makeText(this, "Lengkapi semua kolom wajib!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val body = JsonObject().apply {
                addProperty("id_wisata", idWisata)
                addProperty("kode_pemesanan", kode)
                addProperty("nama_pengunjung", nama)
                addProperty("tanggal_kunjungan", tanggal)
                addProperty("jumlah_tiket", jumlah)
                addProperty("total_harga", total)
                addProperty("status_pemesanan", status)
            }

            lifecycleScope.launch {
                try {
                    val response = if (pemesananEdit == null) {
                        ApiConfig.getApiService().addPemesanan(body)
                    } else {
                        ApiConfig.getApiService().updatePemesanan(pemesananEdit.idPemesanan, body)
                    }

                    if (response.isSuccessful && response.body()?.status == true) {
                        Toast.makeText(this@FormPemesananActivity, "Pemesanan tersimpan!", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@FormPemesananActivity, response.body()?.message ?: "Gagal menyimpan", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@FormPemesananActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        findViewById<MaterialButton>(R.id.btnBatalPemesanan).setOnClickListener { finish() }
    }
}
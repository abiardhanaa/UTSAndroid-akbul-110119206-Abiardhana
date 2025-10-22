package com.example.utsandroid_akbul1_10119206_abiardhana

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.utsandroid_akbul1_10119206_abiardhana.databinding.ActivityFormBinding
import com.example.utsandroid_akbul1_10119206_abiardhana.model.FormData
import java.text.SimpleDateFormat
import java.util.*

class FormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFormBinding
    private var tanggalTerkonfirmasi: Date? = null
    private var tanggalLahir: Date? = null
    private val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViews()
        loadExistingData()
    }

    private fun setupViews() {
        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }

        // Date pickers
        binding.btnTanggalTerkonfirmasi.setOnClickListener {
            showDatePicker { date ->
                tanggalTerkonfirmasi = date
                binding.btnTanggalTerkonfirmasi.text = dateFormat.format(date)
            }
        }

        binding.btnTanggalLahir.setOnClickListener {
            showDatePicker { date ->
                tanggalLahir = date
                binding.btnTanggalLahir.text = dateFormat.format(date)
            }
        }

        // Submit button
        binding.btnSimpan.setOnClickListener {
            submitForm()
        }
    }

    private fun loadExistingData() {
        FormDataHolder.formData?.let { data ->
            // Load jenis tes
            when (data.jenisTes) {
                "Rapid Antigen" -> binding.rbRapidAntigen.isChecked = true
                "PCR" -> binding.rbPcr.isChecked = true
            }

            // Load dates
            data.tanggalTerkonfirmasi?.let {
                tanggalTerkonfirmasi = it
                binding.btnTanggalTerkonfirmasi.text = dateFormat.format(it)
            }

            // Load NIK
            binding.etNik.setText(data.nik)

            // Load Nama
            binding.etNama.setText(data.nama)

            // Load Tanggal Lahir
            data.tanggalLahir?.let {
                tanggalLahir = it
                binding.btnTanggalLahir.text = dateFormat.format(it)
            }

            // Load Jenis Kelamin
            when (data.jenisKelamin) {
                "Laki-laki" -> binding.rbLakiLaki.isChecked = true
                "Perempuan" -> binding.rbPerempuan.isChecked = true
            }

            // Load Hubungan
            when (data.hubunganDenganAnda) {
                "Orangtua" -> binding.rbOrangtua.isChecked = true
                "Suami/Istri" -> binding.rbSuamiIstri.isChecked = true
                "Anak" -> binding.rbAnak.isChecked = true
                "Kerabat Lainnya" -> binding.rbKerabatLainnya.isChecked = true
            }

            // Load agreement
            binding.cbAgreement.isChecked = data.agreement
        }
    }

    private fun showDatePicker(onDateSelected: (Date) -> Unit) {
        val calendar = Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                onDateSelected(calendar.time)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun submitForm() {
        // Get selected radio button values
        val jenisTes = when (binding.rgJenisTes.checkedRadioButtonId) {
            R.id.rb_rapid_antigen -> "Rapid Antigen"
            R.id.rb_pcr -> "PCR"
            else -> ""
        }

        val nik = binding.etNik.text.toString()
        val nama = binding.etNama.text.toString()

        val jenisKelamin = when (binding.rgJenisKelamin.checkedRadioButtonId) {
            R.id.rb_laki_laki -> "Laki-laki"
            R.id.rb_perempuan -> "Perempuan"
            else -> ""
        }

        val hubunganDenganAnda = when (binding.rgHubungan.checkedRadioButtonId) {
            R.id.rb_orangtua -> "Orangtua"
            R.id.rb_suami_istri -> "Suami/Istri"
            R.id.rb_anak -> "Anak"
            R.id.rb_kerabat_lainnya -> "Kerabat Lainnya"
            else -> ""
        }

        // Validation
        if (jenisTes.isEmpty()) {
            Toast.makeText(this, "Mohon pilih Jenis Tes", Toast.LENGTH_SHORT).show()
            return
        }

        if (tanggalTerkonfirmasi == null) {
            Toast.makeText(this, "Mohon pilih Tanggal Terkonfirmasi", Toast.LENGTH_SHORT).show()
            return
        }

        if (nik.isEmpty()) {
            Toast.makeText(this, "Mohon isi NIK", Toast.LENGTH_SHORT).show()
            return
        }

        if (nik.length != 16) {
            Toast.makeText(this, "NIK harus 16 digit", Toast.LENGTH_SHORT).show()
            return
        }

        if (nama.isEmpty()) {
            Toast.makeText(this, "Mohon isi Nama", Toast.LENGTH_SHORT).show()
            return
        }

        if (tanggalLahir == null) {
            Toast.makeText(this, "Mohon pilih Tanggal Lahir", Toast.LENGTH_SHORT).show()
            return
        }

        if (jenisKelamin.isEmpty()) {
            Toast.makeText(this, "Mohon pilih Jenis Kelamin", Toast.LENGTH_SHORT).show()
            return
        }

        if (hubunganDenganAnda.isEmpty()) {
            Toast.makeText(this, "Mohon pilih Hubungan Dengan Anda", Toast.LENGTH_SHORT).show()
            return
        }

        if (!binding.cbAgreement.isChecked) {
            Toast.makeText(this, "Mohon centang persetujuan", Toast.LENGTH_SHORT).show()
            return
        }

        // Save data
        val formData = FormData(
            jenisTes = jenisTes,
            tanggalTerkonfirmasi = tanggalTerkonfirmasi,
            nik = nik,
            nama = nama,
            tanggalLahir = tanggalLahir,
            jenisKelamin = jenisKelamin,
            hubunganDenganAnda = hubunganDenganAnda,
            agreement = binding.cbAgreement.isChecked
        )

        FormDataHolder.formData = formData

        // Navigate to result
        val intent = Intent(this, ResultActivity::class.java)
        startActivity(intent)
    }
}
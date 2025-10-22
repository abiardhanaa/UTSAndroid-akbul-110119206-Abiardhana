package com.example.utsandroid_akbul1_10119206_abiardhana

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.utsandroid_akbul1_10119206_abiardhana.databinding.ActivityResultBinding
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.text.SimpleDateFormat
import java.util.*

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    private val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayData()
        setupViews()
    }

    private fun setupViews() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnUbah.setOnClickListener {
            // Go back to form with existing data
            finish()
        }

        binding.btnDapatkanAkses.setOnClickListener {
            showBottomSheet()
        }
    }

    private fun displayData() {
        FormDataHolder.formData?.let { data ->
            binding.tvJenisTes.text = data.jenisTes
            binding.tvTanggalTerkonfirmasi.text = data.tanggalTerkonfirmasi?.let { dateFormat.format(it) } ?: "-"
            binding.tvNik.text = data.nik
            binding.tvNama.text = data.nama
            binding.tvTanggalLahir.text = data.tanggalLahir?.let { dateFormat.format(it) } ?: "-"
            binding.tvJenisKelamin.text = data.jenisKelamin
            binding.tvHubungan.text = data.hubunganDenganAnda
        } ?: run {
            finish()
        }
    }

    private fun showBottomSheet() {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_success, null)
        bottomSheetDialog.setContentView(view)

        view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_ok).setOnClickListener {
            bottomSheetDialog.dismiss()
            // Clear data and go back to form
            FormDataHolder.clearData()

            // Clear back stack and go to form
            val intent = Intent(this, FormActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        bottomSheetDialog.show()
    }
}
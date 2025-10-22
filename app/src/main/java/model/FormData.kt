package com.example.utsandroid_akbul1_10119206_abiardhana.model

import java.util.Date

data class FormData(
    val jenisTes: String,
    val tanggalTerkonfirmasi: Date?,
    val nik: String,
    val nama: String,
    val tanggalLahir: Date?,
    val jenisKelamin: String,
    val hubunganDenganAnda: String,
    val agreement: Boolean
)
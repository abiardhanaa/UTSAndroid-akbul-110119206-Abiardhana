package com.example.utsandroid_akbul1_10119206_abiardhana

import com.example.utsandroid_akbul1_10119206_abiardhana.model.FormData

// Singleton object to hold form data between activities
object FormDataHolder {
    var formData: FormData? = null

    fun clearData() {
        formData = null
    }
}
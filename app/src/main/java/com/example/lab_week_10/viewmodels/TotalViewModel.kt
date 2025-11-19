package com.example.lab_week_10.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TotalViewModel : ViewModel() {
    val total = MutableLiveData<Int>(0)

    fun incrementTotal() {
        val currentTotal = total.value ?: 0

        total.value = currentTotal + 1
    }
}
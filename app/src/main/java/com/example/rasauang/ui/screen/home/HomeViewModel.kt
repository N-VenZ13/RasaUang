package com.example.rasauang.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rasauang.data.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    // 1. Ambil Total Pemasukan
    val totalIncome: StateFlow<Long> = repository.getTotalIncome()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    // 2. Ambil Total Pengeluaran
    val totalExpense: StateFlow<Long> = repository.getTotalExpense()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    // 3. 🔥 Hitung Saldo Total Otomatis (Pemasukan - Pengeluaran)
    // combine akan otomatis menghitung ulang setiap kali ada data baru di database!
    val totalBalance: StateFlow<Long> = combine(
        repository.getTotalIncome(),
        repository.getTotalExpense()
    ) { income, expense ->
        income - expense
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    // 4. Ambil Riwayat Transaksi Terakhir
    val recentTransactions = repository.getAllTransactions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
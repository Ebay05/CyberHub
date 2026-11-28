package com.example.mycyberhub.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycyberhub.data.CveItem
import com.example.mycyberhub.data.MockData
import com.example.mycyberhub.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    private val cveId = savedStateHandle.get<String>("cveId").orEmpty()

    private val _item = MutableStateFlow<CveItem?>(null)
    val item = _item.asStateFlow()

    private val _loading = MutableStateFlow(true)
    val loading = _loading.asStateFlow()

    val plExplanation: String?
        get() = MockData.vulnerabilityGroups
            .flatMap { it.items }
            .firstOrNull { it.id == cveId }?.explanation

    init {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getCves(cveId = cveId, resultsPerPage = 1)
                _item.value = response.vulnerabilities.firstOrNull()
            } catch (_: Exception) {
                _item.value = MockData.mockCves().firstOrNull { it.cve.id == cveId }
            } finally {
                _loading.value = false
            }
        }
    }
}

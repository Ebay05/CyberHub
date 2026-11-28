package com.example.mycyberhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycyberhub.data.CveItem
import com.example.mycyberhub.data.MockData
import com.example.mycyberhub.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CveViewModel : ViewModel() {

    private val _cves = MutableStateFlow<List<CveItem>>(emptyList())
    val cves = _cves.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private var startIndex = 0
    private var hasMore = true

    fun loadCves(pageSize: Int = 20, append: Boolean = false) {
        if (_isLoading.value || (!append && !hasMore)) return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val response = RetrofitClient.api.getCves(
                    resultsPerPage = pageSize,
                    startIndex = if (append) startIndex else 0
                )
                val items = response.vulnerabilities.map { item ->
                    val enriched = item.cve.copy(
                        officialName = item.cve.officialName
                            ?: MockData.officialNameFor(item.cve.id)
                    )
                    item.copy(cve = enriched)
                }
                startIndex = if (append) startIndex + items.size else items.size
                hasMore = response.vulnerabilities.isNotEmpty()
                val base = if (append) _cves.value else emptyList()
                _cves.value = (base + items).distinctBy { it.cve.id }
            } catch (e: Exception) {
                if (_cves.value.isEmpty()) {
                    _cves.value = MockData.mockCves()
                    hasMore = false
                }
                _error.value = e.message ?: "Nie udało się pobrać danych"
            } finally {
                _isLoading.value = false
            }
        }
    }
}

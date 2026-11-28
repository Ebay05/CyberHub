package com.example.mycyberhub.screens.news

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycyberhub.data.repository.CveRepository
import com.example.mycyberhub.viewmodel.CveViewModel

@Composable
fun NewsScreen(
    onCveClick: (String) -> Unit,
    cveViewModel: CveViewModel = viewModel()
) {
    val cves by cveViewModel.cves.collectAsStateWithLifecycle()
    val isLoading by cveViewModel.isLoading.collectAsStateWithLifecycle()
    val error by cveViewModel.error.collectAsStateWithLifecycle()

    var tabIndex by remember { mutableIntStateOf(0) }
    var monthlyCount by remember { mutableIntStateOf(0) }
    var growth by remember { mutableIntStateOf(0) }

    val listState = rememberLazyListState()

    LaunchedEffect(Unit) {
        cveViewModel.loadCves()
        monthlyCount = CveRepository.getMonthlyCveCount()
        growth = CveRepository.getGrowthPercent()
    }

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0 }
            .collect { last ->
                if (last >= cves.size - 5 && last > 0 && !isLoading) {
                    cveViewModel.loadCves(pageSize = 20, append = true)
                }
            }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TabRow(selectedTabIndex = tabIndex) {
            Tab(selected = tabIndex == 0, onClick = { tabIndex = 0 }, text = { Text("Aktualności") })
            Tab(selected = tabIndex == 1, onClick = { tabIndex = 1 }, text = { Text("Statystyki") })
        }

        Spacer(Modifier.height(16.dp))

        if (tabIndex == 0) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Zgłoszenia od początku miesiąca", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(0.6f))
                    Text("$monthlyCount", fontSize = 36.sp, fontWeight = FontWeight.Bold)
                    Text("+$growth% względem poprzedniego miesiąca", color = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(Modifier.height(12.dp))

            if (cves.isEmpty() && isLoading) {
                Box(Modifier.fillMaxWidth().height(120.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            error?.let { Text("Błąd: $it", color = MaterialTheme.colorScheme.error) }

            LazyColumn(state = listState, modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                itemsIndexed(cves, key = { _, item -> item.cve.id }) { index, item ->
                    val cve = item.cve
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onCveClick(cve.id) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                "${index + 1}. ${cve.officialName ?: cve.id}",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            if (cve.officialName != null) {
                                Text(cve.id, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(0.5f))
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                cve.descriptions.firstOrNull { it.lang == "en" }?.value
                                    ?: "Brak opisu",
                                maxLines = 3,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            HorizontalDivider(Modifier.padding(vertical = 8.dp))
                            Text("Opublikowano: ${cve.published.take(10)}", fontSize = 11.sp)
                        }
                    }
                }
                if (isLoading && cves.isNotEmpty()) {
                    item { Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator() } }
                }
            }
        } else {
            StatsTab()
        }
    }
}

@Composable
private fun StatsTab() {
    val months = listOf("I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII")
    val values = listOf(4, 6, 3, 8, 5, 9, 7, 11, 6, 10, 8, 12)
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Zgłoszenia CVE od stycznia", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth().height(200.dp), verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.SpaceBetween) {
            values.forEachIndexed { index, value ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Box(
                        Modifier
                            .height((value * 14).dp)
                            .fillMaxWidth(0.6f)
                            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                    )
                    Text(months[index], fontSize = 9.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Rodzaj zgłoszenia", fontWeight = FontWeight.Bold)
        listOf("Windows" to 8, "Linux" to 6, "Strony WWW" to 10, "Języki programowania" to 4).forEach { (label, count) ->
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(label)
                Text("$count")
            }
        }
    }
}

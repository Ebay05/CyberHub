package com.example.mycyberhub.screens.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycyberhub.data.repository.CveRepository
import com.example.mycyberhub.viewmodel.CveViewModel

@Composable
fun DashboardScreen(
    onCveClick: (String) -> Unit,
    cveViewModel: CveViewModel = viewModel()
) {
    var monthlyCount by remember { mutableIntStateOf(0) }
    var growth by remember { mutableIntStateOf(0) }
    var listExpanded by remember { mutableStateOf(false) }
    var tab by remember { mutableIntStateOf(0) }

    val cves by cveViewModel.cves.collectAsStateWithLifecycle()
    val isLoading by cveViewModel.isLoading.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val sortedCves = cves.sortedByDescending { it.cve.id }

    LaunchedEffect(Unit) {
        monthlyCount = CveRepository.getMonthlyCveCount()
        growth = CveRepository.getGrowthPercent()
        cveViewModel.loadCves()
    }

    LaunchedEffect(listState) {
        snapshotFlow { Pair(listState.firstVisibleItemIndex, listState.firstVisibleItemScrollOffset) }
            .collect { (index, offset) -> listExpanded = index > 0 || offset > 80 }
    }

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0 }
            .collect { last ->
                if (last >= sortedCves.size - 5 && last > 0 && !isLoading) {
                    cveViewModel.loadCves(pageSize = 20, append = true)
                }
            }
    }

    val currentMonth = java.time.LocalDate.now()
        .format(java.time.format.DateTimeFormatter.ofPattern("LLLL yyyy", Locale.forLanguageTag("pl")))
        .replaceFirstChar { it.uppercase() }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            modifier = Modifier.padding(end = 20.dp, top = 12.dp).align(Alignment.TopEnd)
        ) {
            Text(
                text = "${if (growth >= 0) "↑ +$growth%" else "↓ $growth%"}",
                color = if (growth >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }

        Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            TabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Zgłoszenia") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Statystyki") })
            }
            Spacer(Modifier.height(12.dp))
            if (tab == 1) {
                DashboardStats()
            } else {
            AnimatedVisibility(visible = !listExpanded, exit = fadeOut() + shrinkVertically()) {
                Column {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            Modifier.fillMaxWidth().padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Opublikowane podatności".uppercase(),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(0.5f)
                            )
                            Text(monthlyCount.toString(), fontSize = 38.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .then(if (listExpanded) Modifier.fillMaxHeight() else Modifier.heightIn(max = 420.dp))
                    .animateContentSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(sortedCves, key = { _, item -> item.cve.id }) { index, item ->
                    val cve = item.cve
                    val cvss = cve.metrics?.cvssMetricV31?.firstOrNull()?.cvssData
                    val severity = cvss?.baseSeverity ?: "NIEZNANY"

                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onCveClick(cve.id) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    cve.officialName ?: cve.id,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    "#${index + 1}",
                                    color = Color.Gray,
                                    fontSize = 12.sp
                                )
                            }
                            if (cve.officialName != null) {
                                Text(
                                    cve.id,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(0.5f)
                                )
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Severity: $severity · CVSS: ${cvss?.baseScore ?: "Brak danych"}",
                                fontSize = 12.sp
                            )
                            Text("Opublikowano: ${cve.published.take(10)}", fontSize = 11.sp)
                            HorizontalDivider(Modifier.padding(vertical = 8.dp))
                            Text(
                                cve.descriptions.firstOrNull { it.lang == "en" }?.value ?: "Brak opisu",
                                maxLines = 2,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
                if (isLoading) {
                    item {
                        Row(
                            Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
            }
        }
    }
}

@Composable
private fun DashboardStats() {
    var range by remember { mutableIntStateOf(12) }
    var dateFrom by remember { mutableStateOf("") }
    var dateTo by remember { mutableStateOf("") }

    val months = listOf("I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII")
    val values = listOf(4, 6, 3, 8, 5, 9, 7, 11, 6, 10, 8, 0).takeLast(range.coerceAtLeast(3))

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(3, 6, 12).forEach { value ->
                androidx.compose.material3.FilterChip(
                    selected = range == value,
                    onClick = { range = value },
                    label = { Text("$value m-ce") }
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("Od: $dateFrom · Do: $dateTo (wybór daty w wersji web)", fontSize = 11.sp)
        Spacer(Modifier.height(16.dp))
        Text("Zgłoszenia CVE od stycznia", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Row(
            Modifier.fillMaxWidth().height(200.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            values.forEachIndexed { index, value ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Box(
                        Modifier
                            .height((value * 14).dp)
                            .fillMaxWidth(0.6f)
                            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                    )
                    Text(months[months.size - values.size + index], fontSize = 9.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Rodzaj zgłoszenia", fontWeight = FontWeight.Bold)
        listOf(
            "Windows" to 8, "Linux" to 6, "WordPress" to 5, "PHP" to 7,
            "Node" to 4, "Python" to 3, "Java" to 2, ".NET" to 2
        ).forEach { (label, count) ->
            Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(label, fontSize = 12.sp)
                Text("$count", fontSize = 12.sp)
            }
        }
    }
}

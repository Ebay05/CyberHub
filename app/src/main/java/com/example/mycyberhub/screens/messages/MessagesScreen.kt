package com.example.mycyberhub.screens.messages

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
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
import com.example.mycyberhub.data.MockData
import com.example.mycyberhub.data.RssSources

@Composable
fun MessagesSection(onOpen: (String) -> Unit = {}) {
    val messages = remember { MockData.messages }
    var selectedSite by remember { mutableStateOf("Wszystkie") }
    var visibleCount by remember { mutableIntStateOf(20) }
    val listState = rememberLazyListState()

    val sites = listOf("Wszystkie") + messages.map { it.site }.distinct()
    val filtered = if (selectedSite == "Wszystkie") messages else messages.filter { it.site == selectedSite }
    val visible = filtered.take(visibleCount)

    LaunchedEffect(selectedSite) { visibleCount = 20 }

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0 }
            .collect { last ->
                if (last >= visible.size - 3 && last > 0 && visibleCount < filtered.size) {
                    visibleCount = (visibleCount + 10).coerceAtMost(filtered.size)
                }
            }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(key = "header") {
            Text("Aktualności", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(
                "Źródła: ${RssSources.polishSecurity.take(3).joinToString { it.first }}",
                style = MaterialTheme.typography.labelSmall
            )
            Spacer(Modifier.height(4.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                sites.take(6).forEach { site ->
                    FilterChip(
                        selected = selectedSite == site,
                        onClick = { selectedSite = site },
                        label = { Text(site) }
                    )
                }
            }
        }

        items(visible, key = { it.id }) { message ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onOpen(message.id) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(message.title, fontWeight = FontWeight.Bold)
                    Text(message.content, style = MaterialTheme.typography.bodyMedium)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(message.site, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelSmall)
                        Text(message.date, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        if (visibleCount < filtered.size) {
            item(key = "loading") {
                Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.Center) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

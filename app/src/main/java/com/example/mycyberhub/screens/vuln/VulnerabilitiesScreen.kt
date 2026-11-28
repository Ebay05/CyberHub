package com.example.mycyberhub.screens.vuln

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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mycyberhub.data.MockData

@Composable
fun VulnerabilitiesScreen(onCveClick: (String) -> Unit) {
    var expandedGroup by remember { mutableStateOf<String?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Podatności do znajomości", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(MockData.vulnerabilityGroups, key = { it.id }) { group ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(
                            Modifier.fillMaxWidth().clickable {
                                expandedGroup = if (expandedGroup == group.id) null else group.id
                            },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(group.officialName, fontWeight = FontWeight.Bold)
                            Text(group.severity, color = MaterialTheme.colorScheme.primary)
                        }
                        Text(group.description, style = MaterialTheme.typography.bodySmall)
                        if (expandedGroup == group.id) {
                            Spacer(Modifier.height(8.dp))
                            group.items.forEach { item ->
                                Text(
                                    "${item.officialName ?: item.name} (${item.id})",
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.clickable { onCveClick(item.id) }
                                )
                                Text(item.description, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}

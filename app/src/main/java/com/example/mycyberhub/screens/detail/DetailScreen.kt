package com.example.mycyberhub.screens.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycyberhub.components.MainTopBar
import com.example.mycyberhub.viewmodel.DetailViewModel

@Composable
fun DetailScreen(
    onBack: () -> Unit,
    viewModel: DetailViewModel = viewModel()
) {
    val loading by viewModel.loading.collectAsStateWithLifecycle()
    val item by viewModel.item.collectAsStateWithLifecycle()
    val cve = item?.cve

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        MainTopBar(type = "Subview", title = "Szczegóły podatności", onBackClick = onBack)
        Spacer(Modifier.height(12.dp))

        if (loading) {
            CircularProgressIndicator()
            return@Column
        }

        if (cve == null) {
            Text("Nie znaleziono podatności")
            return@Column
        }

        Text(cve.officialName ?: cve.id, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text(cve.id, fontSize = 12.sp)
        Spacer(Modifier.height(12.dp))
        Text("Opis", fontWeight = FontWeight.Bold)
        Text(cve.descriptions.firstOrNull { it.lang == "en" }?.value ?: "Brak opisu")
        Spacer(Modifier.height(12.dp))
        Text("Wyjaśnienie po polsku", fontWeight = FontWeight.Bold)
        Text(viewModel.plExplanation ?: "Brak polskiego wyjaśnienia dla tej podatności.")
        Spacer(Modifier.height(12.dp))
        Text("Data publikacji: ${cve.published.take(10)}", fontSize = 12.sp)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Wróć do aktualności") }
    }
}

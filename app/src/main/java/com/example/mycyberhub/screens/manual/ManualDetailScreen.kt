package com.example.mycyberhub.screens.manual

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mycyberhub.components.MainTopBar

@Composable
fun ManualDetailScreen(title: String, onBack: () -> Unit) {
    val lines = if (
        title == "Jak korzystać z aplikacji"
    ) ManualContent.instructions else ManualContent.detailsFor(title)

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        MainTopBar(type = "Subview", title = title, onBackClick = onBack)
        Spacer(Modifier.height(12.dp))
        lines.forEach { line ->
            Text(line, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
        }
    }
}

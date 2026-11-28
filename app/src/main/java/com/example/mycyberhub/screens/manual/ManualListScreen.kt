package com.example.mycyberhub.screens.manual

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mycyberhub.components.MainTopBar

@Composable
fun ManualListScreen(
    category: String,
    onOpenItem: (String) -> Unit,
    onBack: () -> Unit
) {
    val items = ManualContent.listFor(category)
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        MainTopBar(type = "Subview", title = category, onBackClick = onBack)
        Spacer(Modifier.height(12.dp))
        items.forEach { (name, _) ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onOpenItem(name) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Text(name, modifier = Modifier.padding(16.dp), fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

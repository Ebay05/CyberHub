package com.example.mycyberhub.screens.messages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mycyberhub.components.MainTopBar
import com.example.mycyberhub.data.MockData

@Composable
fun NewsDetailScreen(id: String, onBack: () -> Unit) {
    val message = MockData.messageById(id)
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        MainTopBar(type = "Subview", title = "Aktualność", onBackClick = onBack)
        Spacer(Modifier.height(12.dp))
        if (message == null) {
            Text("Nie znaleziono aktualności")
            return@Column
        }
        Text(message.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(message.content, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Źródło: ${message.site}", style = MaterialTheme.typography.labelMedium)
            Text("Data: ${message.date}", style = MaterialTheme.typography.labelMedium)
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(message.url)))
        }) { Text("Otwórz oryginał") }
    }
}

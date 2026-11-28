package com.example.mycyberhub.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class VulnType(
    val name: String,
    val status: String,
)

@Composable
fun VulnList(
    onVulnerabilitiesClick: () -> Unit = {},
    onCveClick: () -> Unit
) {

    val vulnTypeList = listOf(
        VulnType("CVE", "Wdrożone"),
        VulnType("CWE", "Planowane"),
        VulnType("CPE", "Planowane"),
        VulnType("CVSS", "Planowane"),
        VulnType("MITRE ATT&CK", "Wdrożone"),
        VulnType("OWASP Top 10", "Wdrożone"),
        VulnType("OWASP ASVS", "Planowane"),
        VulnType("OWASP WSTG", "Planowane"),
        VulnType("CAPEC", "Planowane"),
        VulnType("KEV", "Planowane"),
        VulnType("EPSS", "Planowane"),
        VulnType("NVD", "Planowane"),
        VulnType("OSV", "Planowane"),
        VulnType("GHSA", "Planowane"),
        VulnType("CSAF", "Planowane"),
        VulnType("VEX", "Planowane"),
        VulnType("SSVC", "Planowane"),
        VulnType("CERT/CC", "Planowane"),
        VulnType("Exploit-DB", "Planowane"),
        VulnType("SANS CWE Top 25", "Planowane"),
        VulnType("Zero-Day", "Planowane"),
        VulnType("Vendor Advisories", "Planowane")
    )
    LazyVerticalGrid(
        columns = GridCells.Fixed(1),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(vulnTypeList) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                onClick = {
                    if (item.name == "CVE") onCveClick() else onVulnerabilitiesClick()
                },
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.surfaceVariant
                ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(item.status, style = MaterialTheme.typography.labelSmall)

                }
            }
        }
    }
}
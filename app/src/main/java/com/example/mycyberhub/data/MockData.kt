package com.example.mycyberhub.data

data class VulnerabilityGroup(
    val id: String,
    val officialName: String,
    val description: String,
    val category: String,
    val severity: String,
    val items: List<VulnerabilityItem>
)

data class VulnerabilityItem(
    val id: String,
    val name: String,
    val description: String,
    val explanation: String,
    val severity: String,
    val officialName: String? = null
)

data class AppMessage(
    val id: String,
    val title: String,
    val content: String,
    val date: String,
    val site: String,
    val read: Boolean = false,
    val url: String = "https://example.com/news/$id"
)

object MockData {

    val officialNames = mapOf(
        "CVE-2026-2001" to "PHP2Shell",
        "CVE-2026-2002" to "SQL Injection",
        "CVE-2026-3001" to "Log4Shell",
        "CVE-2026-1001" to "Kerberoasting",
        "CVE-2026-1002" to "Living off the Land"
    )

    fun officialNameFor(cveId: String): String? = officialNames[cveId]

    val vulnerabilityGroups = listOf(
        VulnerabilityGroup(
            id = "mitre",
            officialName = "MITRE ATT&CK",
            description = "Baza technik i taktyk używanych przez atakujących.",
            category = "Wywiad zagrożeń",
            severity = "WYSOKI",
            items = listOf(
                VulnerabilityItem(
                    id = "CVE-2026-1001",
                    name = "Kerberoasting",
                    description = "Nadużycie kont usługowych Active Directory do pozyskania haseł.",
                    explanation = "Atakujący pobiera bilet Kerberos konta usługowego i odszyfrowuje go offline. Pomagają silne hasła i ograniczenie uprawnień.",
                    severity = "WYSOKI",
                    officialName = "Kerberoasting"
                ),
                VulnerabilityItem(
                    id = "CVE-2026-1002",
                    name = "Living off the Land",
                    description = "Używanie wbudowanych narzędzi systemowych do ukrycia działań.",
                    explanation = "Zamiast złośliwego oprogramowania wykorzystywany jest PowerShell lub WMI. Pomaga monitorowanie logów i procesów.",
                    severity = "ŚREDNI",
                    officialName = "Living off the Land"
                )
            )
        ),
        VulnerabilityGroup(
            id = "owasp",
            officialName = "OWASP Top 10",
            description = "Najczęstsze podatności aplikacji WWW.",
            category = "Bezpieczeństwo WWW",
            severity = "KRYTYCZNY",
            items = listOf(
                VulnerabilityItem(
                    id = "CVE-2026-2001",
                    name = "Wgranie powłoki PHP",
                    description = "Niebezpieczne przesyłanie plików prowadzi do przejęcia serwera.",
                    explanation = "Aplikacja nie sprawdza typu pliku, więc atakujący umieszcza skrypt PHP i uzyskuje dostęp. Pomaga walidacja i zapis plików poza katalogiem publicznym.",
                    severity = "KRYTYCZNY",
                    officialName = "PHP2Shell"
                ),
                VulnerabilityItem(
                    id = "CVE-2026-2002",
                    name = "Wstrzyknięcie SQL",
                    description = "Dane użytkownika trafiają bezpośrednio do zapytania SQL.",
                    explanation = "Użycie zapytań parametryzowanych eliminuje tę klasę błędów.",
                    severity = "WYSOKI",
                    officialName = "SQL Injection"
                )
            )
        ),
        VulnerabilityGroup(
            id = "other",
            officialName = "Inne podatności",
            description = "Pozostałe znane podatności i błędy konfiguracji.",
            category = "Komunikaty bezpieczeństwa",
            severity = "ŚREDNI",
            items = listOf(
                VulnerabilityItem(
                    id = "CVE-2026-3001",
                    name = "Zdalne wykonanie kodu w Log4j",
                    description = "Podatność JNDI w bibliotece Log4j.",
                    explanation = "Aplikacja interpretuje łańcuch JNDI z żądania i pobiera zdalny ładunek. Pomaga aktualizacja biblioteki i wyłączenie lookupów.",
                    severity = "KRYTYCZNY",
                    officialName = "Log4Shell"
                )
            )
        )
    )

    val messages: List<AppMessage> = (1..30).map { index ->
        val site = RssSources.polishSecurity.map { it.first }.let { sites ->
            listOf("The Hacker News", "BleepingComputer") + sites
        }.let { all -> all[(index - 1) % all.size] }
        AppMessage(
            id = "m$index",
            title = "Aktualność $index — $site",
            content = "Krótki opis zdarzenia $index opublikowany przez $site.",
            date = "2026-11-${(26 - (index % 20)).toString().padStart(2, '0')} ${(8 + index % 10).toString().padStart(2, '0')}:15",
            site = site,
            read = index % 3 == 0
        )
    }

    fun messageById(id: String): AppMessage? = messages.firstOrNull { it.id == id }

    fun mockCves(): List<CveItem> = vulnerabilityGroups.flatMap { group ->
        group.items.map { item ->
            CveItem(
                cve = Cve(
                    id = item.id,
                    published = "2026-11-26T09:00:00.000",
                    descriptions = listOf(CveDescription("en", item.description)),
                    officialName = item.officialName
                )
            )
        }
    }
}

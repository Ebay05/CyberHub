package com.example.mycyberhub.screens.manual

object ManualContent {

    val instructions = listOf(
        "Dashboard: zakładka Zgłoszenia pokazuje licznik i listę CVE; zakładka Statystyki pokazuje wykresy.",
        "Kliknij kartę podatności, aby otworzyć szczegóły z polskim wyjaśnieniem.",
        "Zakładka Podatności zawiera kategorie (CVE, MITRE ATT&CK, OWASP Top 10) i konkretne wpisy.",
        "Zakładka Aktualności pokazuje wiadomości z polskich serwisów bezpieczeństwa z filtrem stron.",
        "W Manualu wybierz Narzędzia i frameworki albo Słownik, aby poznać pojęcia i komendy."
    )

    val tools = listOf(
        "nmap" to listOf("Skanowanie portów i usług.", "Przykład: nmap -sV 192.168.1.1", "Warianty: -sS (SYN), -A (wykrywanie wersji i systemu), -p- (wszystkie porty)."),
        "gobuster" to listOf("Odkrywanie katalogów i plików na serwerze WWW.", "Przykład: gobuster dir -u https://site -w wordlist.txt", "Dodaj -x php,html, aby szukać konkretnych rozszerzeń."),
        "hashcat" to listOf("Odzyskiwanie haseł z hashy.", "Przykład: hashcat -m 0 hashes.txt wordlist.txt", "Wybierz tryb -m zgodny z typem hasha."),
        "hydra" to listOf("Testowanie logowań wielu usług.", "Przykład: hydra -l user -P pass.txt ssh://host", "Używaj tylko na systemach, do których masz uprawnienia."),
        "Burp Suite" to listOf("Proxy do testów aplikacji WWW.", "Przechwytywanie żądań w zakładce Proxy, wysyłanie do Repeatera i Intrudera.", "Nie testuj serwisów bez zgody właściciela.")
    )

    val terms = listOf(
        "CVE" to listOf("Unikalny identyfikator podatności, np. CVE-2026-1234.", "Pozwala jednoznacznie odnieść się do konkretnej luki."),
        "CVSS" to listOf("Skala oceny ważności podatności od 0 do 10.", "Wyższy wynik oznacza większe ryzyko."),
        "CWE" to listOf("Klasyfikacja słabości oprogramowania, np. CWE-89 (SQL Injection)."),
        "OWASP Top 10" to listOf("Lista dziesięciu najczęstszych podatności aplikacji WWW."),
        "MITRE ATT&CK" to listOf("Baza technik i taktyk używanych przez atakujących."),
        "Nmap" to listOf("Narzędzie do skanowania sieci i portów.")
    )

    fun listFor(category: String): List<Pair<String, List<String>>> = when (category) {
        "Narzędzia i frameworki" -> tools
        "Słownik" -> terms
        else -> emptyList()
    }

    fun detailsFor(name: String): List<String> =
        (tools + terms).firstOrNull { it.first.equals(name, ignoreCase = true) }?.second
            ?: instructions
}

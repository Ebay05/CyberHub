package com.example.mycyberhub

import com.example.mycyberhub.data.MockData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class MockDataTest {

    @Test
    fun officialNamesAreAvailable() {
        assertEquals("PHP2Shell", MockData.officialNameFor("CVE-2026-2001"))
        assertEquals("Log4Shell", MockData.officialNameFor("CVE-2026-3001"))
    }

    @Test
    fun vulnerabilityGroupsCoverKnownFrameworks() {
        val names = MockData.vulnerabilityGroups.map { it.officialName }
        assert(names.contains("MITRE ATT&CK"))
        assert(names.contains("OWASP Top 10"))
        assert(MockData.vulnerabilityGroups.any { it.items.any { item -> item.officialName == "PHP2Shell" } })
    }

    @Test
    fun mockExplanationsArePolish() {
        val item = MockData.vulnerabilityGroups
            .flatMap { it.items }
            .first { it.officialName == "PHP2Shell" }
        assert(item.explanation.contains("skrypt PHP"))
        assertNotNull(item.severity)
    }

    @Test
    fun messagesHaveSiteBadges() {
        assert(MockData.messages.any { !it.read })
        assert(MockData.messages.map { it.site }.distinct().size >= 2)
    }
}

package com.example.mycyberhub.data.repository

import com.example.mycyberhub.data.MockData
import com.example.mycyberhub.network.RetrofitClient
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

object CveRepository {

    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS")

    private fun range(month: YearMonth): Pair<String, String> = Pair(
        month.atDay(1).atStartOfDay().format(formatter),
        month.atEndOfMonth().atTime(23, 59, 59, 999_000_000).format(formatter)
    )

    suspend fun getMonthlyCveCount(): Int {
        val month = YearMonth.now(ZoneOffset.UTC)
        val (start, end) = range(month)
        return try {
            RetrofitClient.api.getMonthlyCveCount(startDate = start, endDate = end).totalResults
        } catch (_: Exception) {
            MockData.mockCves().count { it.cve.published.startsWith(month.toString()) }
        }
    }

    suspend fun getPreviousMonthCveCount(): Int {
        val month = YearMonth.now(ZoneOffset.UTC).minusMonths(1)
        val (start, end) = range(month)
        return try {
            RetrofitClient.api.getMonthlyCveCount(startDate = start, endDate = end).totalResults
        } catch (_: Exception) {
            MockData.mockCves().count { it.cve.published.startsWith(month.toString()) } / 2
        }
    }

    suspend fun getGrowthPercent(): Int {
        val current = getMonthlyCveCount()
        val previous = getPreviousMonthCveCount()
        return if (previous == 0) if (current > 0) 100 else 0
        else ((current - previous) * 100) / previous
    }
}

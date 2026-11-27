<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { Bar, Pie } from 'vue-chartjs'
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  BarElement,
  ArcElement,
  Tooltip,
  Legend,
} from 'chart.js'
import { getStatisticsArticles } from '@/services/articleService'
import type { Article } from '@/types/article'

ChartJS.register(CategoryScale, LinearScale, BarElement, ArcElement, Tooltip, Legend)

const articles = ref<Article[]>([])
const range = ref<number>(12)
const dateFrom = ref('')
const dateTo = ref('')

const monthNames = ['I', 'II', 'III', 'IV', 'V', 'VI', 'VII', 'VIII', 'IX', 'X', 'XI', 'XII']

const filtered = computed(() => {
  const now = new Date()
  const startMonth = now.getMonth() - (range.value - 1)
  const from = dateFrom.value ? new Date(dateFrom.value) : null
  const to = dateTo.value ? new Date(dateTo.value) : null

  return articles.value.filter((article) => {
    if (!article.publishedAt) return false
    const date = new Date(article.publishedAt)
    if (Number.isNaN(date.getTime())) return false
    if (date.getFullYear() !== now.getFullYear()) return false
    if (date.getMonth() < startMonth) return false
    if (from && date < from) return false
    if (to && date > to) return false
    return true
  })
})

const barData = computed(() => {
  const now = new Date()
  const startMonth = now.getMonth() - (range.value - 1)
  const counts = monthNames.map((_, index) => {
    const month = startMonth + index
    if (month < 0 || month > 11) return 0
    return filtered.value.filter((article) => new Date(article.publishedAt!).getMonth() === month).length
  })
  return {
    labels: monthNames.map((_, index) => monthNames[startMonth + index] ?? ''),
    datasets: [
      {
        label: 'CVE',
        backgroundColor: '#3b82f6',
        data: counts,
      },
    ],
  }
})

const barOptions = {
  responsive: true,
  maintainAspectRatio: false,
  plugins: { legend: { display: false } },
  scales: {
    x: { ticks: { color: '#94a3b8' }, grid: { color: '#1e293b' } },
    y: { ticks: { color: '#94a3b8', stepSize: 1 }, grid: { color: '#1e293b' } },
  },
}

const platformKeys = ['Windows', 'Linux', 'Web', 'Language'] as const
const platformLabels = ['Windows', 'Linux', 'Web', 'Język programowania'] as const
const platformColors = ['#3b82f6', '#22c55e', '#f59e0b', '#a855f7']

const pieData = computed(() => ({
  labels: [...platformLabels],
  datasets: [
    {
      data: platformLabels.map(
        (platform) => filtered.value.filter((article) => article.platform === platformKeys[platformLabels.indexOf(platform)]).length,
      ),
      backgroundColor: [...platformColors],
    },
  ],
}))

const pieOptions = {
  responsive: true,
  maintainAspectRatio: false,
  plugins: { legend: { labels: { color: '#cbd5e1' } } },
}

const total = computed(() => filtered.value.length)
const activeMonths = computed(
  () => (barData.value.datasets[0]?.data as number[] | undefined)?.filter((count) => count > 0).length ?? 0,
)
const average = computed(() => (activeMonths.value ? Math.round(total.value / activeMonths.value) : 0))
const peakMonth = computed(() => {
  const counts = (barData.value.datasets[0]?.data as number[] | undefined) ?? []
  const max = Math.max(...counts, 0)
  const index = counts.indexOf(max)
  return max > 0 ? (barData.value.labels[index] as string) : '—'
})

onMounted(async () => {
  articles.value = await getStatisticsArticles()
})
</script>

<template>
  <section aria-label="Statystyki" class="space-y-6">
    <div class="grid gap-4 sm:grid-cols-3">
      <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
        <p class="text-sm text-slate-400">Łączna liczba</p>
        <p class="mt-2 text-3xl font-bold text-blue-400">{{ total }}</p>
      </div>
      <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
        <p class="text-sm text-slate-400">Średnia miesięczna</p>
        <p class="mt-2 text-3xl font-bold text-emerald-400">{{ average }}</p>
      </div>
      <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
        <p class="text-sm text-slate-400">Najaktywniejszy miesiąc</p>
        <p class="mt-2 text-3xl font-bold text-amber-400">{{ peakMonth }}</p>
      </div>
    </div>

    <div class="flex flex-wrap items-end gap-4 rounded-xl border border-slate-800 bg-slate-900 p-4">
      <label class="flex flex-col gap-1 text-sm text-slate-400">
        Zakres
        <select v-model.number="range" class="rounded-lg border border-slate-700 bg-slate-800 px-3 py-2 text-slate-100">
          <option :value="3">3 miesiące</option>
          <option :value="6">6 miesięcy</option>
          <option :value="12">12 miesięcy</option>
        </select>
      </label>
      <label class="flex flex-col gap-1 text-sm text-slate-400">
        Od
        <input v-model="dateFrom" type="date" class="rounded-lg border border-slate-700 bg-slate-800 px-3 py-2 text-slate-100" />
      </label>
      <label class="flex flex-col gap-1 text-sm text-slate-400">
        Do
        <input v-model="dateTo" type="date" class="rounded-lg border border-slate-700 bg-slate-800 px-3 py-2 text-slate-100" />
      </label>
    </div>

    <div class="grid gap-6 lg:grid-cols-2">
      <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
        <h3 class="mb-4 font-semibold">Zgłoszenia CVE od stycznia</h3>
        <div class="h-72">
          <Bar :data="barData" :options="barOptions" />
        </div>
      </div>
      <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
        <h3 class="mb-4 font-semibold">Rodzaj zgłoszenia</h3>
        <div class="h-72">
          <Pie :data="pieData" :options="pieOptions" />
        </div>
      </div>
    </div>
  </section>
</template>

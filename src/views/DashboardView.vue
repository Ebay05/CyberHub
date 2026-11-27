<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import {
  Newspaper,
  Landmark,
  ShieldCheck,
  Search,
  Bell,
  Bookmark,
  Settings2,
  TrendingUp,
} from 'lucide-vue-next'
import NewsCard from '@/components/news/NewsCard.vue'
import StatsPanel from '@/components/stats/StatsPanel.vue'
import { newsCategories } from '@/types/category'
import type { Article } from '@/types/article'
import {
  countByMonth,
  getArticlesWithFallback,
  growthPercent,
} from '@/services/articleService'

type Tab = 'news' | 'stats'

const tabs: Tab[] = ['news', 'stats']

const activeTab = ref<Tab>('news')
const activeSection = ref<'polska' | 'cyber'>('polska')
const activeCategory = ref('all')
const searchQuery = ref('')
const articles = ref<Article[]>([])

const categories = computed(() => newsCategories[activeSection.value] ?? [])
const currentCount = computed(() => countByMonth(articles.value, 0))
const previousCount = computed(() => countByMonth(articles.value, 1))
const kpi = computed(() => growthPercent(currentCount.value, previousCount.value))

const filteredArticles = computed(() =>
  articles.value.filter((article) => {
    const matchesSection = article.category
      ? activeSection.value === 'cyber' || article.sourceId === 'mock'
      : true
    const matchesCategory = activeCategory.value === 'all' || article.category === activeCategory.value
    const query = searchQuery.value.trim().toLowerCase()
    const matchesSearch =
      !query ||
      article.title.toLowerCase().includes(query) ||
      (article.description ?? '').toLowerCase().includes(query) ||
      (article.officialName ?? '').toLowerCase().includes(query)
    return matchesSection && matchesCategory && matchesSearch
  }),
)

function changeSection(section: 'polska' | 'cyber') {
  activeSection.value = section
  activeCategory.value = 'all'
}

onMounted(async () => {
  articles.value = await getArticlesWithFallback()
})
</script>

<template>
  <div class="min-h-screen bg-[#0b1120] text-slate-100">
    <header class="flex items-center justify-between border-b border-slate-800 px-6 py-4">
      <div class="flex items-center gap-3">
        <Newspaper class="h-7 w-7 text-blue-500" />
        <div>
          <h1 class="text-lg font-bold">CYBERHUB</h1>
          <p class="text-xs text-slate-400">Osobisty serwis wywiadowczy</p>
        </div>
      </div>

      <div class="flex items-center gap-5 text-slate-400">
        <Search class="h-5 w-5" />
        <Bell class="h-5 w-5" />
        <Bookmark class="h-5 w-5" />
        <Settings2 class="h-5 w-5" />
      </div>
    </header>

    <main class="mx-auto max-w-7xl px-6 py-8">
      <div class="mb-8">
        <h2 class="text-3xl font-bold">Centrum wiadomości</h2>
        <p class="mt-2 text-slate-400">Najważniejsze informacje w jednym miejscu.</p>
      </div>

      <section class="mb-8 grid gap-4 sm:grid-cols-2" aria-label="Miesięczne statystyki">
        <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
          <p class="text-sm text-slate-400">Zgłoszenia w tym miesiącu</p>
          <p class="mt-2 text-4xl font-bold text-blue-400">{{ currentCount }}</p>
          <p class="mt-1 text-xs text-slate-500">Poprzedni miesiąc: {{ previousCount }}</p>
        </div>
        <div class="rounded-xl border border-slate-800 bg-slate-900 p-5">
          <p class="text-sm text-slate-400">Więcej niż w zeszłym miesiącu</p>
          <p class="mt-2 flex items-center gap-2 text-4xl font-bold text-emerald-400">
            <TrendingUp class="h-7 w-7" />
            {{ kpi }}%
          </p>
        </div>
      </section>

      <div class="mb-6 flex gap-2 border-b border-slate-800" role="tablist" aria-label="Widoki dashboardu">
        <button
          v-for="tab in tabs"
          :key="tab"
          role="tab"
          type="button"
          :aria-selected="activeTab === tab"
          class="border-b-2 px-4 py-3 text-sm font-semibold transition"
          :class="
            activeTab === tab
              ? 'border-blue-500 text-blue-400'
              : 'border-transparent text-slate-400 hover:text-slate-200'
          "
          @click="activeTab = tab"
        >
          {{ tab === 'news' ? 'Aktualności' : 'Statystyki' }}
        </button>
      </div>

      <template v-if="activeTab === 'news'">
        <div class="mb-6 grid grid-cols-2 gap-4">
          <button
            @click="changeSection('polska')"
            class="flex items-center gap-3 rounded-xl border p-5 text-left transition"
            :class="
              activeSection === 'polska'
                ? 'border-blue-500 bg-blue-500/10'
                : 'border-slate-800 bg-slate-900 hover:bg-slate-800'
            "
          >
            <Landmark class="h-6 w-6 text-blue-400" />
            <div>
              <p class="font-semibold">Polska</p>
              <p class="text-xs text-slate-400">Wiadomości krajowe</p>
            </div>
          </button>

          <button
            @click="changeSection('cyber')"
            class="flex items-center gap-3 rounded-xl border p-5 text-left transition"
            :class="
              activeSection === 'cyber'
                ? 'border-blue-500 bg-blue-500/10'
                : 'border-slate-800 bg-slate-900 hover:bg-slate-800'
            "
          >
            <ShieldCheck class="h-6 w-6 text-blue-400" />
            <div>
              <p class="font-semibold">Cyber</p>
              <p class="text-xs text-slate-400">Wywiad cyberbezpieczeństwa</p>
            </div>
          </button>
        </div>

        <div class="mb-6 flex flex-wrap gap-2">
          <button
            v-for="category in categories"
            :key="category.id"
            @click="activeCategory = category.id"
            class="rounded-full border px-4 py-2 text-sm transition"
            :class="
              activeCategory === category.id
                ? 'border-blue-500 bg-blue-600 text-white'
                : 'border-slate-700 bg-slate-900 text-slate-300 hover:bg-slate-800'
            "
          >
            {{ category.label }}
          </button>
        </div>

        <div class="mb-6">
          <input
            v-model="searchQuery"
            type="search"
            placeholder="Szukaj wiadomości..."
            class="w-full rounded-xl border border-slate-700 bg-slate-900 px-4 py-3 outline-none focus:border-blue-500"
          />
        </div>

        <section aria-label="Lista artykułów">
          <div class="mb-4 flex items-center justify-between">
            <h3 class="text-xl font-semibold">
              {{ categories.find((c) => c.id === activeCategory)?.label }}
            </h3>
            <span class="text-sm text-slate-500">Najnowsze</span>
          </div>

          <div v-if="filteredArticles.length" class="grid gap-4 md:grid-cols-2">
            <NewsCard v-for="article in filteredArticles" :key="article.id" :article="article" />
          </div>
          <div v-else class="rounded-xl border border-slate-800 bg-slate-900 p-8 text-center">
            <Newspaper class="mx-auto mb-3 h-10 w-10 text-slate-600" />
            <p class="font-medium">Brak wiadomości</p>
            <p class="mt-1 text-sm text-slate-500">
              Artykuły pojawią się tutaj po podłączeniu źródeł.
            </p>
          </div>
        </section>
      </template>

      <StatsPanel v-else />
    </main>
  </div>
</template>

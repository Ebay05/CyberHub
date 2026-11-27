<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { ArrowLeft, ExternalLink } from 'lucide-vue-next'
import { getArticlesWithFallback } from '@/services/articleService'
import { findCve, type CveEntry } from '@/services/vulnerabilityService'
import type { Article } from '@/types/article'

const route = useRoute()
const article = ref<Article | null>(null)
const cve = ref<CveEntry | null>(null)
const loading = ref(true)

const platformLabels: Record<string, string> = {
  Windows: 'Windows',
  Linux: 'Linux',
  Web: 'Strona WWW',
  Language: 'Język programowania',
}

const categoryLabels: Record<string, string> = {
  cve: 'Nowe podatności',
  exploits: 'Exploity i PoC',
  malware: 'Malware',
  incidents: 'Cyberataki',
  'threat-intel': 'Wywiad zagrożeń',
  cert: 'CERT / CSIRT',
  advisories: 'Komunikaty bezpieczeństwa',
  'ai-security': 'Bezpieczeństwo AI',
  systems: 'Systemy i infrastruktura',
  'web-security': 'Bezpieczeństwo WWW',
  politics: 'Polityka',
  economy: 'Gospodarka',
  technology: 'Technologia',
  science: 'Nauka',
  security: 'Bezpieczeństwo',
  law: 'Prawo',
}

const published = computed(() => {
  if (!article.value?.publishedAt) return 'Brak daty'
  const date = new Date(article.value.publishedAt)
  if (Number.isNaN(date.getTime())) return 'Brak daty'
  return new Intl.DateTimeFormat('pl-PL', { dateStyle: 'long', timeStyle: 'short' }).format(date)
})

function labelFor(value: string, labels: Record<string, string>) {
  return labels[value] ?? value
}

onMounted(async () => {
  const id = String(route.params.id ?? '')
  cve.value = findCve(id)
  if (!cve.value) {
    const articles = await getArticlesWithFallback()
    article.value = articles.find((item) => item.id === id) ?? null
  }
  loading.value = false
})
</script>

<template>
  <div class="min-h-screen bg-[#0b1120] px-6 py-10 text-slate-100">
    <div class="mx-auto max-w-3xl">
      <RouterLink to="/" class="mb-6 inline-flex items-center gap-2 text-sm text-blue-400 hover:text-blue-300">
        <ArrowLeft :size="16" />
        Wróć do aktualności
      </RouterLink>

      <p v-if="loading" class="text-slate-400">Ładowanie szczegółów...</p>

      <section
        v-else-if="cve"
        class="rounded-xl border border-slate-800 bg-slate-900 p-6"
        aria-label="Szczegóły podatności CVE"
      >
        <span class="rounded-md bg-red-500/10 px-2 py-1 text-xs text-red-400">{{ cve.severity }}</span>
        <h1 class="mt-4 text-2xl font-bold leading-snug">{{ cve.name }}</h1>
        <p class="mt-2 text-sm text-blue-400">{{ cve.id }}</p>
        <p class="mt-5 leading-relaxed text-slate-300">{{ cve.description }}</p>
        <div class="mt-6 rounded-lg border border-slate-800 bg-slate-950 p-5">
          <h2 class="font-semibold">Wyjaśnienie</h2>
          <p class="mt-2 text-sm leading-relaxed text-slate-300">{{ cve.explanation }}</p>
        </div>
        <a
          v-if="cve.cveUrl"
          :href="cve.cveUrl"
          target="_blank"
          rel="noopener noreferrer"
          class="mt-6 inline-flex items-center gap-2 rounded-lg bg-blue-500/10 px-4 py-2 text-sm text-blue-400"
        >
          Zobacz wpis CVE
          <ExternalLink :size="15" />
        </a>
      </section>

      <section
        v-else-if="article"
        class="rounded-xl border border-slate-800 bg-slate-900 p-6"
        aria-label="Szczegóły podatności"
      >
        <span class="rounded-md bg-red-500/10 px-2 py-1 text-xs text-red-400">
          {{ labelFor(article.category, categoryLabels) }}
        </span>

        <h1 class="mt-4 text-2xl font-bold leading-snug">
          {{ article.officialName || article.title }}
        </h1>
        <p v-if="article.officialName" class="mt-2 text-sm text-slate-400">
          {{ article.title }}
        </p>

        <p class="mt-5 leading-relaxed text-slate-300">{{ article.description }}</p>

        <dl class="mt-6 grid gap-4 border-t border-slate-800 pt-6 sm:grid-cols-2">
          <div>
            <dt class="text-xs text-slate-500">Data publikacji</dt>
            <dd class="mt-1 text-sm text-slate-200">{{ published }}</dd>
          </div>
          <div>
            <dt class="text-xs text-slate-500">Źródło</dt>
            <dd class="mt-1 text-sm text-slate-200">{{ article.sourceName }}</dd>
          </div>
          <div>
            <dt class="text-xs text-slate-500">Platforma</dt>
            <dd class="mt-1 text-sm text-slate-200">
              {{ article.platform ? labelFor(article.platform, platformLabels) : 'Nie podano' }}
            </dd>
          </div>
          <div>
            <dt class="text-xs text-slate-500">Wynik CVSS</dt>
            <dd class="mt-1 text-sm text-slate-200">{{ article.cvss ?? 'Nie podano' }}</dd>
          </div>
        </dl>

        <a
          :href="article.url"
          target="_blank"
          rel="noopener noreferrer"
          class="mt-6 inline-flex items-center gap-2 rounded-lg bg-red-500/10 px-4 py-2 text-sm text-red-400 hover:bg-red-500/20"
        >
          Czytaj oryginał
          <ExternalLink :size="15" />
        </a>
      </section>

      <section v-else class="rounded-xl border border-slate-800 bg-slate-900 p-8 text-center">
        <p class="font-medium">Nie znaleziono zgłoszenia</p>
        <p class="mt-1 text-sm text-slate-500">Wróć do listy i wybierz inną pozycję.</p>
      </section>
    </div>
  </div>
</template>

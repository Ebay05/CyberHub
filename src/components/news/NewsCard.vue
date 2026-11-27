<script setup lang="ts">
import { RouterLink } from 'vue-router'
import { ExternalLink } from 'lucide-vue-next'
import type { Article } from '@/types/article'

defineProps<{
  article: Article
}>()

const categoryLabels: Record<string, string> = {
  cve: 'Podatności',
  exploits: 'Exploity',
  malware: 'Malware',
  incidents: 'Ataki',
  'threat-intel': 'Wywiad zagrożeń',
  cert: 'CERT',
  advisories: 'Komunikaty',
  'ai-security': 'AI',
  systems: 'Systemy',
  'web-security': 'WWW',
  politics: 'Polityka',
  economy: 'Gospodarka',
  technology: 'Technologia',
  science: 'Nauka',
  security: 'Bezpieczeństwo',
  law: 'Prawo',
}

function labelFor(category: string) {
  return categoryLabels[category] ?? category.toUpperCase()
}

function formatDate(date: string | null) {
  if (!date) return 'Brak daty'

  const parsedDate = new Date(date)

  if (Number.isNaN(parsedDate.getTime())) return 'Brak daty'

  return new Intl.DateTimeFormat('pl-PL', {
    dateStyle: 'medium',
    timeStyle: 'short',
  }).format(parsedDate)
}
</script>

<template>
  <article
    class="rounded-xl border border-white/10 bg-[#121722] p-5 transition hover:border-red-500/40"
  >
    <div class="mb-3 flex flex-wrap items-center gap-3">
      <span class="rounded-md bg-red-500/10 px-2 py-1 text-xs text-red-400">
        {{ labelFor(article.category) }}
      </span>

      <span class="text-xs text-gray-400">
        {{ article.sourceName }}
      </span>

      <span class="text-xs text-gray-500">
        {{ formatDate(article.publishedAt) }}
      </span>
    </div>

    <h3 class="text-lg font-semibold leading-snug">
      {{ article.officialName || article.title }}
    </h3>

    <p v-if="article.officialName" class="mt-1 text-sm text-gray-500">
      {{ article.title }}
    </p>

    <p class="mt-3 line-clamp-3 text-sm leading-relaxed text-gray-400">
      {{ article.description }}
    </p>

    <RouterLink
      :to="{ name: 'detail', params: { id: article.id } }"
      class="mt-5 inline-flex items-center gap-2 text-sm text-blue-400 hover:text-blue-300"
    >
      Szczegóły
      <ExternalLink :size="15" />
    </RouterLink>

    <a
      :href="article.url"
      target="_blank"
      rel="noopener noreferrer"
      class="mt-5 inline-flex items-center gap-2 text-sm text-red-400 hover:text-red-300"
    >
      Czytaj oryginał
      <ExternalLink :size="15" />
    </a>
  </article>
</template>

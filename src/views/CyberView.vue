<script setup lang="ts">
import { onMounted, ref, computed } from 'vue'
import { fetchArticles } from '@/services/articleService'
import type { Article } from '@/types/article'
import { RefreshCw, Newspaper } from 'lucide-vue-next'
import NewsCard from '@/components/news/NewsCard.vue'

const articles = ref<Article[]>([])
const loading = ref(true)
const error = ref<string | null>(null)

const formattedArticles = computed(() => {
  return articles.value.filter((article) => {
    const content = `${article.title} ${article.description}`.toLowerCase()

    if (selectedCategory.value === 'all') return true

    if (selectedCategory.value === 'vulnerabilities') {
      return /cve|vulnerabilit|exploit|zero-day|patch|flaw|podatnoś|luka bezpieczeństwa/.test(
        content,
      )
    }

    if (selectedCategory.value === 'attacks') {
      return /attack|breach|phishing|ransomware|intrusion|ddos|cyberattack|atak/.test(content)
    }

    if (selectedCategory.value === 'malware') {
      return /malware|trojan|spyware|botnet|worm|virus|infostealer|złośliwe oprogramowanie/.test(
        content,
      )
    }

    return !/cve|vulnerabilit|exploit|zero-day|patch|flaw|podatnoś|luka bezpieczeństwa|attack|breach|phishing|ransomware|intrusion|ddos|cyberattack|atak|malware|trojan|spyware|botnet|worm|virus|infostealer|złośliwe oprogramowanie/.test(
      content,
    )
  })
})

async function loadArticles() {
  loading.value = true
  error.value = null

  try {
    const data = await fetchArticles()

    console.log('Pobrane artykuły:', data)

    articles.value = data
  } catch (err) {
    console.error('Błąd pobierania:', err)
    error.value = 'Nie udało się pobrać wiadomości.'
  } finally {
    loading.value = false
  }
}

const selectedCategory = ref('all')

const categories = [
  { label: 'Wszystkie', value: 'all' },
  { label: 'Podatności', value: 'vulnerabilities' },
  { label: 'Ataki', value: 'attacks' },
  { label: 'Malware', value: 'malware' },
  { label: 'Inne', value: 'other' },
]

const searchQuery = ref('')

onMounted(loadArticles)
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-8 text-white">
    <header class="mb-8 flex items-center justify-between">
      <div>
        <p class="text-sm text-red-400">CYBERHUB / CYBER</p>
        <h1 class="mt-2 text-3xl font-bold">Cyberbezpieczeństwo</h1>
        <p class="mt-2 text-gray-400">Najnowsze wiadomości ze świata cyberbezpieczeństwa.</p>
      </div>

      <button
        @click="loadArticles"
        :disabled="loading"
        class="flex items-center gap-2 rounded-lg bg-[#171e2a] px-4 py-2 text-sm hover:bg-[#222d3d] disabled:opacity-50"
      >
        <RefreshCw :size="16" />
        Odśwież
      </button>
    </header>

    <div class="mb-6 flex flex-wrap gap-2">
      <button
        v-for="category in categories"
        :key="category.value"
        @click="selectedCategory = category.value"
        class="rounded-lg px-4 py-2 text-sm transition"
        :class="
          selectedCategory === category.value
            ? 'bg-red-500 text-white'
            : 'bg-[#171e2a] text-gray-400 hover:bg-[#222d3d] hover:text-white'
        "
      >
        {{ category.label }}
      </button>
    </div>

    <div class="mb-6 flex items-center justify-between">
      <h2 class="text-xl font-semibold">Najnowsze artykuły</h2>
      <span class="text-sm text-gray-400"> {{ articles.length }} artykułów </span>
    </div>

    <div
      v-if="loading"
      class="rounded-xl border border-white/10 bg-[#121722] p-10 text-center text-gray-400"
    >
      Pobieranie wiadomości...
    </div>

    <div
      v-else-if="error"
      class="rounded-xl border border-red-500/20 bg-[#121722] p-10 text-center"
    >
      <p class="text-red-400">{{ error }}</p>
      <button @click="loadArticles" class="mt-4 text-sm text-white underline">
        Spróbuj ponownie
      </button>
    </div>

    <div
      v-else-if="formattedArticles.length === 0"
      class="rounded-xl border border-white/10 bg-[#121722] p-10 text-center"
    >
      <Newspaper :size="32" class="mx-auto mb-3 text-gray-500" />
      <p class="text-gray-400">Brak dostępnych artykułów.</p>
    </div>

    <section v-else class="grid gap-4">
      <NewsCard v-for="article in formattedArticles" :key="article.id" :article="article" />
    </section>
  </main>
</template>

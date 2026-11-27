<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { Mail, MailOpen } from 'lucide-vue-next'
import { getMessages, type Message } from '@/services/messageService'

const messages = ref<Message[]>([])
const activeSite = ref<string>('all')

const sites = computed(() => {
  const unique = [...new Set(messages.value.map((message) => message.site))]
  return ['all', ...unique]
})

const filtered = computed(() =>
  activeSite.value === 'all'
    ? messages.value
    : messages.value.filter((message) => message.site === activeSite.value),
)

const unreadCount = computed(() => messages.value.filter((message) => !message.read).length)

function formatDate(value: string) {
  const date = new Date(value)
  if (Number.isNaN(date.getTime())) return 'Brak daty'
  return new Intl.DateTimeFormat('pl-PL', { dateStyle: 'medium', timeStyle: 'short' }).format(date)
}

function markAsRead(message: Message) {
  message.read = true
}

onMounted(async () => {
  messages.value = await getMessages()
})
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-6 text-white sm:p-8">
    <header class="mb-8">
      <p class="text-sm text-gray-400">CYBERHUB / WIADOMOŚCI</p>
      <h1 class="mt-2 text-3xl font-bold">Wiadomości</h1>
      <p class="mt-2 text-gray-400">Nieprzeczytane: {{ unreadCount }}</p>
    </header>

    <div class="mb-6 flex flex-wrap gap-2" aria-label="Filtry stron">
      <button
        v-for="site in sites"
        :key="site"
        type="button"
        class="rounded-full border px-4 py-2 text-sm transition"
        :class="
          activeSite === site
            ? 'border-blue-500 bg-blue-600 text-white'
            : 'border-slate-700 bg-slate-900 text-slate-300 hover:bg-slate-800'
        "
        @click="activeSite = site"
      >
        {{ site === 'all' ? 'Wszystkie' : site }}
      </button>
    </div>

    <section aria-label="Lista wiadomości" class="grid gap-4 lg:grid-cols-2">
      <article
        v-for="message in filtered"
        :key="message.id"
        class="rounded-xl border bg-[#121722] p-5 transition"
        :class="message.read ? 'border-white/10' : 'border-blue-500/60'"
      >
        <div class="mb-3 flex flex-wrap items-center gap-3">
          <span class="rounded-md bg-blue-500/10 px-2 py-1 text-xs text-blue-400">
            {{ message.site }}
          </span>
          <span class="text-xs text-gray-500">{{ formatDate(message.date) }}</span>
          <span class="flex items-center gap-1 text-xs" :class="message.read ? 'text-gray-500' : 'text-blue-400'">
            <MailOpen v-if="message.read" :size="14" />
            <Mail v-else :size="14" />
            {{ message.read ? 'Przeczytane' : 'Nieprzeczytane' }}
          </span>
        </div>

        <h2 class="text-lg font-semibold">{{ message.title }}</h2>
        <p class="mt-2 text-sm leading-relaxed text-gray-400">{{ message.content }}</p>

        <button
          v-if="!message.read"
          type="button"
          class="mt-4 rounded-lg border border-blue-500 px-3 py-2 text-sm text-blue-400 hover:bg-blue-500/10"
          @click="markAsRead(message)"
        >
          Oznacz jako przeczytane
        </button>
      </article>
    </section>

    <p v-if="!filtered.length" class="mt-6 text-center text-gray-400">Brak wiadomości dla tej strony.</p>
  </main>
</template>

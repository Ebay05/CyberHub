<script setup lang="ts">
import { ref } from 'vue'

const sources = ref([
  { name: 'NVD', type: 'CVE Database', enabled: true },
  { name: 'GitHub Security Advisories', type: 'Security Advisories', enabled: true },
  { name: 'CERT Polska', type: 'Cybersecurity', enabled: true },
  { name: 'RSS Feeds', type: 'News', enabled: true },
])
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-8 text-white">
    <header class="mb-8">
      <p class="text-sm text-gray-400">CYBERHUB / KONFIGURACJA</p>
      <h1 class="mt-2 text-3xl font-bold">Źródła</h1>
      <p class="mt-2 text-gray-400">Zarządzaj źródłami wiadomości i danych o podatnościach.</p>
    </header>

    <section class="space-y-3">
      <article
        v-for="source in sources"
        :key="source.name"
        class="flex items-center justify-between rounded-xl border border-white/10 bg-[#121722] p-5"
      >
        <div>
          <h2 class="font-semibold">{{ source.name }}</h2>
          <p class="mt-1 text-sm text-gray-400">{{ source.type }}</p>
        </div>

        <button
          @click="source.enabled = !source.enabled"
          class="rounded-lg px-3 py-2 text-sm"
          :class="
            source.enabled ? 'bg-green-500/15 text-green-400' : 'bg-gray-500/15 text-gray-400'
          "
        >
          {{ source.enabled ? 'Aktywne' : 'Wyłączone' }}
        </button>
      </article>
    </section>
  </main>
</template>

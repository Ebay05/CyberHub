<script setup lang="ts">
import { ref } from 'vue'

const categories = [
  'Wszystkie',
  'Polityka i administracja',
  'Gospodarka i biznes',
  'Technologia i innowacje',
  'Nauka i badania',
  'Bezpieczeństwo państwa',
  'Prawo i regulacje',
]

const activeCategory = ref('Wszystkie')
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-8 text-white">
    <header class="mb-8">
      <p class="text-sm text-blue-400">CYBERHUB / POLSKA</p>
      <h1 class="mt-2 text-3xl font-bold">Polska</h1>
      <p class="mt-2 text-gray-400">Najważniejsze wiadomości, wydarzenia i informacje z kraju.</p>
    </header>

    <nav class="mb-8 flex flex-wrap gap-2">
      <button
        v-for="category in categories"
        :key="category"
        @click="activeCategory = category"
        class="rounded-lg px-4 py-2 text-sm"
        :class="
          activeCategory === category
            ? 'bg-blue-600 text-white'
            : 'bg-[#171e2a] text-gray-400 hover:text-white'
        "
      >
        {{ category }}
      </button>
    </nav>

    <section>
      <h2 class="mb-4 text-xl font-semibold">{{ activeCategory }}</h2>
      <div class="rounded-xl border border-white/10 bg-[#121722] p-10 text-center">
        <p class="text-gray-400">Brak wiadomości w tej kategorii.</p>
      </div>
    </section>
  </main>
</template>

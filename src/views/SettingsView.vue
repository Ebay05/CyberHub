<script setup lang="ts">
import { ref } from 'vue'

const language = ref('pl')
const theme = ref('dark')
const notifications = ref(true)
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-8 text-white">
    <header class="mb-8">
      <p class="text-sm text-gray-400">CYBERHUB / KONFIGURACJA</p>
      <h1 class="mt-2 text-3xl font-bold">Ustawienia</h1>
      <p class="mt-2 text-gray-400">Dostosuj działanie aplikacji do swoich potrzeb.</p>
    </header>

    <section class="max-w-2xl space-y-5">
      <div class="rounded-xl border border-white/10 bg-[#121722] p-5">
        <label class="mb-2 block font-semibold">Język aplikacji</label>
        <select v-model="language" class="w-full rounded-lg bg-[#202938] p-3">
          <option value="pl">Polski</option>
          <option value="en">Angielski</option>
        </select>
      </div>

      <div class="rounded-xl border border-white/10 bg-[#121722] p-5">
        <label class="mb-2 block font-semibold">Motyw</label>
        <select v-model="theme" class="w-full rounded-lg bg-[#202938] p-3">
          <option value="dark">Ciemny</option>
          <option value="light">Jasny</option>
        </select>
      </div>

      <div
        class="flex items-center justify-between rounded-xl border border-white/10 bg-[#121722] p-5"
      >
        <span class="font-semibold">Powiadomienia</span>
        <input v-model="notifications" type="checkbox" />
      </div>
    </section>
  </main>
</template>

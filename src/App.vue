<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
</script>

<template>
  <nav aria-label="Nawigacja główna" class="flex flex-wrap gap-2 border-b border-slate-800 bg-[#0b0e14] px-6 py-3 text-sm">
    <RouterLink to="/" class="text-blue-400 hover:underline">Aktualności</RouterLink>
    <RouterLink to="/podatnosci" class="text-blue-400 hover:underline">Podatności</RouterLink>
    <RouterLink to="/wiadomosci" class="text-blue-400 hover:underline">Wiadomości</RouterLink>
    <RouterLink to="/manual" class="text-blue-400 hover:underline">Instrukcja</RouterLink>
  </nav>
  <RouterView />
</template>

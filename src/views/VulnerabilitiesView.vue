<script setup lang="ts">
import { ref } from 'vue'
import { RouterLink } from 'vue-router'
import { ChevronDown, ExternalLink } from 'lucide-vue-next'
import {
  VULNERABILITY_GROUPS,
  type CveEntry,
} from '@/services/vulnerabilityService'

const expanded = ref<string | null>(null)

function toggle(id: string) {
  expanded.value = expanded.value === id ? null : id
}

function severityClass(severity: CveEntry['severity']) {
  return severity === 'Krytyczny'
    ? 'bg-red-500/10 text-red-400'
    : severity === 'Wysoki'
      ? 'bg-amber-500/10 text-amber-400'
      : 'bg-blue-500/10 text-blue-400'
}
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-6 text-white sm:p-8">
    <header class="mb-8">
      <p class="text-sm text-gray-400">CYBERHUB / PODATNOŚCI</p>
      <h1 class="mt-2 text-3xl font-bold">Podatności do znajomości</h1>
      <p class="mt-2 text-gray-400">Grupy zagrożeń i konkretne wpisy CVE z polskim wyjaśnieniem.</p>
    </header>

    <section aria-label="Grupy podatności" class="grid gap-4 lg:grid-cols-2">
      <article
        v-for="group in VULNERABILITY_GROUPS"
        :key="group.id"
        class="rounded-xl border border-white/10 bg-[#121722] p-5"
      >
        <button
          type="button"
          class="flex w-full items-center justify-between gap-3 text-left"
          :aria-expanded="expanded === group.id"
          @click="toggle(group.id)"
        >
          <span>
            <span class="block text-lg font-semibold">{{ group.officialName }}</span>
            <span class="mt-1 block text-sm text-gray-400">{{ group.description }}</span>
          </span>
          <ChevronDown
            :size="20"
            class="shrink-0 text-blue-400 transition"
            :class="{ 'rotate-180': expanded === group.id }"
          />
        </button>

        <div class="mt-3 flex flex-wrap gap-2">
          <span class="rounded-md bg-slate-800 px-2 py-1 text-xs text-slate-300">{{ group.category }}</span>
          <span class="rounded-md px-2 py-1 text-xs" :class="severityClass(group.severity)">
            {{ group.severity }}
          </span>
          <a
            v-if="group.cveUrl"
            :href="group.cveUrl"
            target="_blank"
            rel="noopener noreferrer"
            class="rounded-md px-2 py-1 text-xs text-blue-400 hover:underline"
          >
            CVE ↗
          </a>
        </div>

        <ul v-if="expanded === group.id" class="mt-5 space-y-3 border-t border-slate-800 pt-4">
          <li v-for="cve in group.items" :key="cve.id" class="rounded-lg bg-slate-900 p-4">
            <RouterLink
              :to="{ name: 'detail', params: { id: cve.id } }"
              class="font-semibold text-blue-400 hover:underline"
            >
              {{ cve.name }} ({{ cve.id }})
            </RouterLink>
            <p class="mt-1 text-sm text-gray-400">{{ cve.description }}</p>
            <div class="mt-2 flex items-center gap-2">
              <span class="rounded px-2 py-1 text-xs" :class="severityClass(cve.severity)">{{ cve.severity }}</span>
              <a
                v-if="cve.cveUrl"
                :href="cve.cveUrl"
                target="_blank"
                rel="noopener noreferrer"
                class="inline-flex items-center gap-1 text-xs text-blue-400 hover:underline"
              >
                CVE <ExternalLink :size="12" />
              </a>
            </div>
          </li>
        </ul>
      </article>
    </section>
  </main>
</template>

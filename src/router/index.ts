import { createRouter, createWebHistory } from 'vue-router'

import DashboardView from '@/views/DashboardView.vue'
import PolandView from '@/views/PolandView.vue'
import CyberView from '@/views/CyberView.vue'
import SavedView from '@/views/SavedView.vue'
import HistoryView from '@/views/HistoryView.vue'
import SourcesView from '@/views/SourcesView.vue'
import SettingsView from '@/views/SettingsView.vue'
import DetailView from '@/views/DetailView.vue'
import MessagesView from '@/views/MessagesView.vue'
import ManualView from '@/views/ManualView.vue'
import VulnerabilitiesView from '@/views/VulnerabilitiesView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),

  routes: [
    {
      path: '/',
      name: 'dashboard',
      component: DashboardView,
    },
    {
      path: '/cve/:id',
      name: 'detail',
      component: DetailView,
    },
    {
      path: '/wiadomosci',
      name: 'messages',
      component: MessagesView,
    },
    {
      path: '/podatnosci',
      name: 'vulnerabilities',
      component: VulnerabilitiesView,
    },
    {
      path: '/manual',
      name: 'manual',
      component: ManualView,
    },
    {
      path: '/polska',
      name: 'poland',
      component: PolandView,
    },
    {
      path: '/cyber',
      name: 'cyber',
      component: CyberView,
    },
    {
      path: '/saved',
      name: 'saved',
      component: SavedView,
    },
    {
      path: '/history',
      name: 'history',
      component: HistoryView,
    },
    {
      path: '/sources',
      name: 'sources',
      component: SourcesView,
    },
    {
      path: '/settings',
      name: 'settings',
      component: SettingsView,
    },
  ],
})

export default router

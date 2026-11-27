import { describe, it, expect, vi } from 'vitest'
import { mount, flushPromises } from '@vue/test-utils'

vi.mock('vue-router', () => ({
  useRoute: () => ({ params: { id: 'mock-php2shell' } }),
  RouterLink: {
    name: 'RouterLink',
    props: ['to'],
    template: '<a><slot /></a>',
  },
}))

vi.mock('@/services/articleService', () => ({
  getArticlesWithFallback: async () => [
    {
      id: 'mock-php2shell',
      title: 'PHP shell technique',
      description: 'Szczegółowy opis podatności.',
      url: 'https://example.com/php2shell',
      publishedAt: '2026-11-03T12:00:00Z',
      sourceId: 'mock',
      sourceName: 'Security Feed',
      category: 'cve',
      officialName: 'PHP2Shell',
      platform: 'Web',
      cvss: '9.8',
    },
  ],
}))

import DetailView from '../views/DetailView.vue'

describe('DetailView', () => {
  it('shows official name, Polish labels and CVSS', async () => {
    const wrapper = mount(DetailView)
    await flushPromises()
    const text = wrapper.text()
    expect(text).toContain('PHP2Shell')
    expect(text).toContain('Szczegółowy opis podatności.')
    expect(text).toContain('Data publikacji')
    expect(text).toContain('Platforma')
    expect(text).toContain('Strona WWW')
    expect(text).toContain('Wynik CVSS')
    expect(text).toContain('9.8')
    expect(text).toContain('Wróć do aktualności')
    expect(wrapper.find('a[href="https://example.com/php2shell"]').attributes('rel')).toContain('noopener')
  })
})

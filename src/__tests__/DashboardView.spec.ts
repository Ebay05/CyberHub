import { describe, it, expect, vi } from 'vitest'
import { mount, flushPromises } from '@vue/test-utils'

vi.mock('vue-router', () => ({
  RouterLink: {
    name: 'RouterLink',
    props: ['to'],
    template: '<a><slot /></a>',
  },
}))

vi.mock('vue-chartjs', () => ({
  Bar: { name: 'Bar', props: ['data', 'options'], template: '<div class="bar-chart" />' },
  Pie: { name: 'Pie', props: ['data', 'options'], template: '<div class="pie-chart" />' },
}))

vi.mock('@/services/articleService', () => ({
  getStatisticsArticles: async () => [],
  countByMonth: (articles: { publishedAt: string | null }[], monthsAgo: number) => {
    const now = new Date()
    return articles.filter((article) => {
      if (!article.publishedAt) return false
      const date = new Date(article.publishedAt)
      return (
        !Number.isNaN(date.getTime()) &&
        date.getFullYear() === now.getFullYear() &&
        date.getMonth() === now.getMonth() - monthsAgo
      )
    }).length
  },
  growthPercent: (current: number, previous: number) =>
    previous === 0 ? (current > 0 ? 100 : 0) : Math.round(((current - previous) / previous) * 100),
  getArticlesWithFallback: async () => {
    const monthDate = (monthsAgo: number, day: number) =>
      new Date(new Date().getFullYear(), new Date().getMonth() - monthsAgo, day, 12).toISOString()
    return [
      {
        id: 'a1',
        title: 'Original PHP headline',
        description: 'Details',
        url: 'https://example.com/a1',
        publishedAt: monthDate(0, 3),
        sourceId: 'mock',
        sourceName: 'Feed',
        category: 'cve',
        officialName: 'PHP2Shell',
      },
      {
        id: 'a2',
        title: 'Second story',
        description: 'Details',
        url: 'https://example.com/a2',
        publishedAt: monthDate(0, 10),
        sourceId: 'mock',
        sourceName: 'Feed',
        category: 'cve',
      },
      {
        id: 'old1',
        title: 'Older story',
        description: 'Details',
        url: 'https://example.com/old1',
        publishedAt: monthDate(1, 10),
        sourceId: 'mock',
        sourceName: 'Feed',
        category: 'cve',
      },
    ]
  },
}))

import DashboardView from '../views/DashboardView.vue'

describe('DashboardView', () => {
  it('shows current month count and KPI vs previous month', async () => {
    const wrapper = mount(DashboardView)
    await flushPromises()
    const text = wrapper.text()
    expect(text).toContain('Zgłoszenia w tym miesiącu')
    expect(text).toContain('Więcej niż w zeszłym miesiącu')
    expect(text).toContain('2')
    expect(text).toContain('100%')
  })

  it('defaults to Aktualności tab and shows official article names', async () => {
    const wrapper = mount(DashboardView)
    await flushPromises()
    const tabs = wrapper.findAll('[role="tab"]')
    expect(tabs).toHaveLength(2)
    expect(tabs[0]?.attributes('aria-selected')).toBe('true')
    expect(wrapper.text()).toContain('PHP2Shell')
    expect(wrapper.text()).toContain('Original PHP headline')
  })

  it('uses Polish UI copy without English placeholders', async () => {
    const wrapper = mount(DashboardView)
    await flushPromises()
    const text = wrapper.text()
    for (const english of ['Personal intelligence feed', 'Security intelligence', 'No articles', 'Loading...']) {
      expect(text).not.toContain(english)
    }
    expect(text).toContain('Centrum wiadomości')
    expect(text).toContain('Osobisty serwis wywiadowczy')
  })

  it('switches to Statystyki placeholder', async () => {
    const wrapper = mount(DashboardView)
    await flushPromises()
    await wrapper.findAll('[role="tab"]')[1]?.trigger('click')
    expect(wrapper.text()).toContain('Zgłoszenia CVE od stycznia')
    expect(wrapper.text()).toContain('Rodzaj zgłoszenia')
    expect(wrapper.findAll('article')).toHaveLength(0)
  })
})

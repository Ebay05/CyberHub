import { describe, it, expect, vi } from 'vitest'
import { mount, flushPromises } from '@vue/test-utils'

vi.mock('vue-chartjs', () => ({
  Bar: { name: 'Bar', props: ['data', 'options'], template: '<div class="bar-chart" />' },
  Pie: { name: 'Pie', props: ['data', 'options'], template: '<div class="pie-chart" />' },
}))

vi.mock('@/services/articleService', () => ({
  getStatisticsArticles: async () => {
    const now = new Date()
    const at = (month: number, day: number, platform: string) => ({
      id: `${month}-${day}`,
      title: `CVE ${month}-${day}`,
      description: '',
      url: 'https://example.com',
      publishedAt: new Date(now.getFullYear(), month, day, 12).toISOString(),
      sourceId: 'mock',
      sourceName: 'Feed',
      category: 'cve',
      platform,
    })
    return [
      at(0, 5, 'Windows'),
      at(0, 15, 'Linux'),
      at(1, 5, 'Web'),
      at(2, 5, 'Language'),
    ]
  },
}))

import StatsPanel from '../components/stats/StatsPanel.vue'

describe('StatsPanel', () => {
  it('shows summary cards and both charts', async () => {
    const wrapper = mount(StatsPanel)
    await flushPromises()
    const text = wrapper.text()
    expect(text).toContain('Łączna liczba')
    expect(text).toContain('Średnia miesięczna')
    expect(text).toContain('Najaktywniejszy miesiąc')
    expect(wrapper.find('.bar-chart').exists()).toBe(true)
    expect(wrapper.find('.pie-chart').exists()).toBe(true)
  })

  it('supports range and date filtering', async () => {
    const wrapper = mount(StatsPanel)
    await flushPromises()
    const select = wrapper.find('select')
    expect(select.findAll('option').map((option) => option.text())).toEqual([
      '3 miesiące',
      '6 miesięcy',
      '12 miesięcy',
    ])

    await wrapper.findAll('input[type="date"]')[0]?.setValue('2099-01-01')
    expect(wrapper.text()).toContain('0')
  })
})

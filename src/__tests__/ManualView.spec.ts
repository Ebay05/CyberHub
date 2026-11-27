import { describe, it, expect } from 'vitest'
import { mount } from '@vue/test-utils'
import ManualView from '../views/ManualView.vue'

describe('ManualView', () => {
  it('contains complete documentation sections in Polish', () => {
    const wrapper = mount(ManualView)
    const text = wrapper.text()
    for (const heading of [
      'Szybki start',
      'Jak korzystać z dashboardu',
      'Jak czytać statystyki',
      'Jak zarządzać źródłami',
      'Jak zapisać artykuł',
      'Jak korzystać z wiadomości',
      'Widok szczegółowy',
      'FAQ i skróty',
    ]) {
      expect(text).toContain(heading)
    }
    expect(wrapper.findAll('[aria-label="Spis treści"] a').length).toBe(8)
  })

  it('has navigation links to each section', () => {
    const wrapper = mount(ManualView)
    const links = wrapper.findAll('[aria-label="Spis treści"] a')
    expect(links[0]?.attributes('href')).toBe('#start')
    expect(links[5]?.attributes('href')).toBe('#messages')
  })
})

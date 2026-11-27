import { describe, it, expect, vi } from 'vitest'
import { mount } from '@vue/test-utils'

vi.mock('vue-router', () => ({
  RouterLink: {
    name: 'RouterLink',
    props: ['to'],
    template: '<a><slot /></a>',
  },
}))

import VulnerabilitiesView from '../views/VulnerabilitiesView.vue'

describe('VulnerabilitiesView', () => {
  it('lists vulnerability groups with official names', () => {
    const wrapper = mount(VulnerabilitiesView)
    const text = wrapper.text()
    expect(text).toContain('MITRE ATT&CK')
    expect(text).toContain('OWASP Top 10')
    expect(text).toContain('Inne podatności')
  })

  it('expands a group and shows concrete CVE entries', async () => {
    const wrapper = mount(VulnerabilitiesView)
    const buttons = wrapper.findAll('button[aria-expanded]')
    expect(buttons.length).toBe(3)
    await buttons[1]?.trigger('click')
    const text = wrapper.text()
    expect(text).toContain('PHP2Shell (CVE-2026-2001)')
    expect(text).toContain('SQL Injection (CVE-2026-2002)')
    expect(buttons[1]?.attributes('aria-expanded')).toBe('true')
  })
})

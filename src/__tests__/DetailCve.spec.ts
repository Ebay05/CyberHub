import { describe, it, expect, vi } from 'vitest'
import { mount, flushPromises } from '@vue/test-utils'

vi.mock('vue-router', () => ({
  useRoute: () => ({ params: { id: 'CVE-2026-2001' } }),
  RouterLink: {
    name: 'RouterLink',
    props: ['to'],
    template: '<a><slot /></a>',
  },
}))

import DetailView from '../views/DetailView.vue'

describe('DetailView — CVE', () => {
  it('shows translated CVE description and explanation', async () => {
    const wrapper = mount(DetailView)
    await flushPromises()
    const text = wrapper.text()
    expect(text).toContain('PHP2Shell')
    expect(text).toContain('CVE-2026-2001')
    expect(text).toContain('Wyjaśnienie')
    expect(text).toContain('skrypt PHP')
    expect(wrapper.find('a[href*="CVE-2026-2001"]').exists()).toBe(true)
  })
})

import { describe, it, expect } from 'vitest'
import { mount, flushPromises } from '@vue/test-utils'
import MessagesView from '../views/MessagesView.vue'

describe('MessagesView', () => {
  it('shows all badge first and filters messages by site', async () => {
    const wrapper = mount(MessagesView)
    await flushPromises()
    const badges = wrapper.findAll('[aria-label="Filtry stron"] button')
    expect(badges[0]?.text()).toBe('Wszystkie')
    expect(wrapper.findAll('article')).toHaveLength(4)

    await badges[1]?.trigger('click')
    expect(wrapper.findAll('article').length).toBeGreaterThan(0)
    expect(wrapper.text()).not.toContain('Ostrzeżenie o phishing-u')
  })

  it('marks a message as read', async () => {
    const wrapper = mount(MessagesView)
    await flushPromises()
    expect(wrapper.text()).toContain('Nieprzeczytane')
    const button = wrapper.findAll('button').find((item) => item.text() === 'Oznacz jako przeczytane')
    await button?.trigger('click')
    expect(wrapper.text()).toContain('Przeczytane')
  })
})

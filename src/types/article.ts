export interface Article {
  id: string
  title: string
  description: string
  url: string
  publishedAt: string | null
  sourceId: string
  sourceName: string
  category: string
  officialName?: string
  platform?: 'Windows' | 'Linux' | 'Web' | 'Language'
  cvss?: string
}

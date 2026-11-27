import type { Article } from '@/types/article'

export async function fetchArticles(): Promise<Article[]> {
  const response = await fetch('/api/articles')

  if (!response.ok) {
    throw new Error('Nie udało się pobrać artykułów')
  }

  return response.json()
}

function monthDate(monthsAgo: number, day: number): string {
  const now = new Date()
  const date = new Date(now.getFullYear(), now.getMonth() - monthsAgo, day, 12)
  return date.toISOString()
}

export const MOCK_ARTICLES: Article[] = [
  {
    id: 'mock-php2shell',
    title: 'PHP2Shell: new webshell technique observed in the wild',
    description: 'Attackers combine a PHP upload flaw with a reverse shell payload.',
    url: 'https://example.com/php2shell',
    publishedAt: monthDate(0, 3),
    sourceId: 'mock',
    sourceName: 'Security Feed',
    category: 'cve',
    officialName: 'PHP2Shell',
    cvss: '9.8',
    platform: 'Web',
  },
  {
    id: 'mock-kerberoasting',
    title: 'Kerberoasting returns via dormant accounts',
    description: 'Active Directory monitoring still misses service principal abuse.',
    url: 'https://example.com/kerberoasting',
    publishedAt: monthDate(0, 8),
    sourceId: 'mock',
    sourceName: 'Security Feed',
    category: 'threat-intel',
    officialName: 'Kerberoasting',
  },
  {
    id: 'mock-log4shell',
    title: 'Log4Shell variants continue to appear',
    description: 'Legacy Java services remain exposed to JNDI lookups.',
    url: 'https://example.com/log4shell',
    publishedAt: monthDate(0, 14),
    sourceId: 'mock',
    sourceName: 'Security Feed',
    category: 'exploits',
    officialName: 'Log4Shell',
  },
  {
    id: 'mock-proxyfall',
    title: 'ProxyFall: edge devices under attack',
    description: 'A new campaign targets misconfigured reverse proxies.',
    url: 'https://example.com/proxyfall',
    publishedAt: monthDate(0, 20),
    sourceId: 'mock',
    sourceName: 'Security Feed',
    category: 'incidents',
    officialName: 'ProxyFall',
  },
  {
    id: 'mock-prev-1',
    title: 'Older advisory: credential stuffing wave',
    description: 'Previous month baseline record.',
    url: 'https://example.com/older-1',
    publishedAt: monthDate(1, 10),
    sourceId: 'mock',
    sourceName: 'Security Feed',
    category: 'advisories',
  },
  {
    id: 'mock-prev-2',
    title: 'Older advisory: browser sandbox escape',
    description: 'Previous month baseline record.',
    url: 'https://example.com/older-2',
    publishedAt: monthDate(1, 18),
    sourceId: 'mock',
    sourceName: 'Security Feed',
    category: 'cve',
  },
]

/** Tries the API and falls back to local mock data when it is unavailable or empty. */
export async function getArticlesWithFallback(): Promise<Article[]> {
  try {
    const articles = await fetchArticles()
    return articles.length ? articles : MOCK_ARTICLES
  } catch {
    return MOCK_ARTICLES
  }
}

export function countByMonth(articles: Article[], monthsAgo: number): number {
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
}

export function growthPercent(current: number, previous: number): number {
  if (previous === 0) return current > 0 ? 100 : 0
  return Math.round(((current - previous) / previous) * 100)
}

const platforms: Array<NonNullable<Article['platform']>> = ['Windows', 'Linux', 'Web', 'Language']

function yearDate(monthIndex: number, day: number): string {
  const now = new Date()
  return new Date(now.getFullYear(), monthIndex, day, 12).toISOString()
}

/** Mock series for the statistics tab: CVE submissions across the current year. */
export const MOCK_YEAR_ARTICLES: Article[] = Array.from({ length: 12 }, (_, monthIndex) =>
  Array.from({ length: 2 + ((monthIndex * 3) % 5) }, (_, index) => ({
    id: `year-${monthIndex}-${index}`,
    title: `CVE report ${monthIndex + 1}.${index + 1}`,
    description: 'Synthetic entry for statistics charts.',
    url: `https://example.com/cve/${monthIndex + 1}/${index + 1}`,
    publishedAt: yearDate(monthIndex, 5 + index * 4),
    sourceId: 'mock-year',
    sourceName: 'CVE Feed',
    category: 'cve',
    platform: platforms[(monthIndex + index) % platforms.length],
  })),
).flat()

export async function getStatisticsArticles(): Promise<Article[]> {
  try {
    const articles = await fetchArticles()
    return articles.length ? articles : MOCK_YEAR_ARTICLES
  } catch {
    return MOCK_YEAR_ARTICLES
  }
}

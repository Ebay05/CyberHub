import express from 'express'
import Parser from 'rss-parser'

const app = express()
const parser = new Parser()
const PORT = 3001

const feeds = [
  {
    id: 'the-hacker-news',
    name: 'The Hacker News',
    url: 'https://feeds.feedburner.com/TheHackersNews',
    category: 'cyber',
  },
]

app.get('/api/articles', async (_req, res) => {
  try {
    const results = await Promise.all(
      feeds.map(async (feed) => {
        try {
          const parsed = await parser.parseURL(feed.url)

          return parsed.items.map((item) => ({
            id: item.guid || item.link,
            title: item.title || 'Bez tytułu',
            description: item.contentSnippet || item.content || '',
            url: item.link || '',
            publishedAt: item.isoDate || item.pubDate || null,
            sourceId: feed.id,
            sourceName: feed.name,
            category: feed.category,
          }))
        } catch (error) {
          console.error(`RSS error: ${feed.name}`, error)
          return []
        }
      }),
    )

    const articles = results
      .flat()
      .sort(
        (a, b) => new Date(b.publishedAt || 0).getTime() - new Date(a.publishedAt || 0).getTime(),
      )

    res.json(articles)
  } catch (error) {
    console.error(error)
    res.status(500).json({ message: 'Nie udało się pobrać wiadomości' })
  }
})

app.listen(PORT, () => {
  console.log(`RSS server działa na http://localhost:${PORT}`)
})

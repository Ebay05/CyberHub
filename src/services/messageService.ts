export interface Message {
  id: string
  title: string
  content: string
  date: string
  site: string
  read: boolean
}

export const MOCK_MESSAGES: Message[] = [
  {
    id: 'm1',
    title: 'Nowy raport CVE',
    content: 'Opublikowano nowy wpis dotyczący podatności PHP2Shell.',
    date: '2026-11-26T09:15:00Z',
    site: 'The Hacker News',
    read: false,
  },
  {
    id: 'm2',
    title: 'Aktualizacja CERT',
    content: 'Komunikat CERT dotyczy eskalacji uprawnień w systemach Windows.',
    date: '2026-11-25T14:40:00Z',
    site: 'CERT Polska',
    read: true,
  },
  {
    id: 'm3',
    title: 'Podsumowanie tygodnia',
    content: 'Zestawienie najważniejszych incydentów z bieżącego tygodnia.',
    date: '2026-11-24T18:05:00Z',
    site: 'The Hacker News',
    read: true,
  },
  {
    id: 'm4',
    title: 'Ostrzeżenie o phishing-u',
    content: 'Kampania phishingowa wykorzystuje fałszywe strony logowania.',
    date: '2026-11-23T11:20:00Z',
    site: 'Niebezpiecznik',
    read: false,
  },
]

export async function getMessages(): Promise<Message[]> {
  return MOCK_MESSAGES
}

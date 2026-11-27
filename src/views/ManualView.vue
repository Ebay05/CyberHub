<script setup lang="ts">
const sections = [
  {
    id: 'start',
    title: 'Szybki start',
    items: [
      'Otwórz stronę główną — domyślnie widzisz zakładkę „Aktualności".',
      'Karty licznika pokazują liczbę zgłoszeń w bieżącym miesiącu oraz zmianę względem poprzedniego.',
      'Wybierz zakładkę „Statystyki", aby zobaczyć wykresy i podsumowanie.',
    ],
  },
  {
    id: 'dashboard',
    title: 'Jak korzystać z dashboardu',
    items: [
      'Wybierz sekcję „Polska" lub „Cyber", aby zawęzić listę artykułów.',
      'Użyj przycisków kategorii (np. „Podatności", „Cyberataki"), aby filtrować wiadomości.',
      'Wpisz frazę w pole wyszukiwania, aby znaleźć artykuł po tytule, opisie lub oficjalnej nazwie.',
      'Kliknij „Szczegóły" na karcie, aby przejść do widoku podatności.',
    ],
  },
  {
    id: 'stats',
    title: 'Jak czytać statystyki',
    items: [
      'Wykres słupkowy pokazuje liczbę zgłoszeń CVE od stycznia bieżącego roku.',
      'Wybierz zakres 3, 6 lub 12 miesięcy albo ustaw daty „Od" i „Do".',
      'Wykres kołowy przedstawia podział zgłoszeń na platformy: Windows, Linux, strony WWW i języki programowania.',
      'Karty podsumowania pokazują łączną liczbę, średnią miesięczną i najaktywniejszy miesiąc.',
    ],
  },
  {
    id: 'sources',
    title: 'Jak zarządzać źródłami',
    items: [
      'Przejdź do zakładki „Źródła", aby zobaczyć listę aktywnych źródeł danych.',
      'Źródła są pobierane przez serwer RSS i udostępniane przez endpoint /api/articles.',
      'Jeśli API jest niedostępne, aplikacja korzysta z danych testowych — nie wyświetla błędu.',
    ],
  },
  {
    id: 'saved',
    title: 'Jak zapisać artykuł',
    items: [
      'Zakładka „Zapisane" gromadzi wybrane artykuły i informacje.',
      'Widok „Historia" pokazuje ostatnio przeglądane wiadomości.',
      'Zapisane pozycje pozostają dostępne po przełączeniu zakładek.',
    ],
  },
  {
    id: 'messages',
    title: 'Jak korzystać z wiadomości',
    items: [
      'Przejdź do zakładki „Wiadomości" (/wiadomosci), aby zobaczyć listę powiadomień.',
      'Badge’y z nazwami stron filtrują wiadomości; pierwszy badge „Wszystkie" pokazuje wszystkie.',
      'Status „Nieprzeczytane" wskazuje nowe pozycje — oznacz je jako przeczytane przyciskiem na karcie.',
    ],
  },
  {
    id: 'detail',
    title: 'Widok szczegółowy',
    items: [
      'Adres /cve/:id otwiera szczegóły wybranej podatności.',
      'Widok pokazuje oficjalną nazwę (np. PHP2Shell), opis, datę, źródło, platformę i wynik CVSS.',
      'Link „Czytaj oryginał" otwiera artykuł źródłowy w nowej karcie.',
    ],
  },
  {
    id: 'faq',
    title: 'FAQ i skróty',
    items: [
      'Dlaczego widzę dane testowe? — serwer RSS może być nieuruchomiony; aplikacja używa wtedy bezpiecznych danych zastępczych.',
      'Czy mogę zmienić język? — tak, w zakładce „Ustawienia" dostępny jest polski i angielski.',
      'Skróty interfejsu: kliknięcie karty otwiera szczegóły, przycisk „Wróć do aktualności" wraca do listy.',
      'Szukasz helpu? — ta zakładka jest podręcznikiem użytkownika; ustawienia znajdziesz w „Ustawienia".',
    ],
  },
]
</script>

<template>
  <main class="min-h-screen bg-[#0b0e14] p-6 text-white sm:p-8">
    <header class="mb-8">
      <p class="text-sm text-gray-400">CYBERHUB / POMOC</p>
      <h1 class="mt-2 text-3xl font-bold">Instrukcja obsługi</h1>
      <p class="mt-2 text-gray-400">Przewodnik po funkcjach aplikacji — od dashboardu po statystyki.</p>
    </header>

    <nav aria-label="Spis treści" class="mb-8 flex flex-wrap gap-2">
      <a
        v-for="section in sections"
        :key="section.id"
        :href="`#${section.id}`"
        class="rounded-full border border-slate-700 bg-slate-900 px-4 py-2 text-sm text-slate-300 hover:border-blue-500"
      >
        {{ section.title }}
      </a>
    </nav>

    <div class="grid gap-5 lg:grid-cols-2">
      <section
        v-for="section in sections"
        :id="section.id"
        :key="section.id"
        class="rounded-xl border border-white/10 bg-[#121722] p-6"
        :aria-label="section.title"
      >
        <h2 class="text-xl font-semibold">{{ section.title }}</h2>
        <ul class="mt-4 space-y-2 text-sm leading-relaxed text-gray-300">
          <li v-for="(item, index) in section.items" :key="index" class="flex gap-2">
            <span class="text-blue-400">›</span>
            <span>{{ item }}</span>
          </li>
        </ul>
      </section>
    </div>
  </main>
</template>

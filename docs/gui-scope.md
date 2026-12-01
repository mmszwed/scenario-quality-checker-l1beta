# Zakres GUI

Użytkownik może wkleić scenariusz JSON, zobaczyć wyniki analizy i skorzystać z eksportu oraz ograniczania głębokości na jednym ekranie.

## Układ ekranu

- **Nagłówek:** nazwa „Scenario Quality Checker” i jedno zdanie o tym, co można zrobić.
- **Po lewej:** edytor JSON z etykietą oraz przyciski **Wczytaj przykład** i **Analizuj**. Gotowy przykład to [„Dodanie książki”](examples/dodanie-ksiazki.json).
- **Po prawej:** dwa liczniki, **Wszystkie kroki** i **Kroki ze słowami kluczowymi**, oraz lista **Kroki bez aktora** z numerem i tekstem każdego kroku. Gdy lista jest pusta, pokaż „Brak kroków bez aktora”.
- **Pod wynikami:** przycisk **Eksportuj tekst**, pole **Maksymalna głębokość** i przycisk **Ogranicz głębokość**. Tekst eksportu i uproszczony JSON mają odrębne podglądy z możliwością skopiowania. Uproszczony wynik pozostawia oryginał w edytorze.
- **Na telefonie:** edytor i wyniki układają się jeden pod drugim. Użyj spójnych kolorów, czytelnych odstępów, dobrego kontrastu i widocznego fokusu klawiatury.

## Integracja z aplikacją

Spring Boot serwuje stronę pod `/` i API z tego samego JAR-a. Pliki HTML, CSS i JavaScript trafiają do `src/main/resources/static/`. Przeglądarka wysyła żądania do API pod tym samym adresem, a reguły analizy, eksportu i przycinania pozostają w Javie.

Analiza używa `POST /api/scenarios/analyze`. Ograniczanie głębokości używa `POST /api/scenarios/depth-limit?maxDepth=1`, gdzie `1` to przykładowa wartość z formularza. Eksport używa `POST /api/scenarios/export`. Obecnie eksport odpowiada zwykłym tekstem, a docelowy kontrakt integracji przewiduje pole `text` w JSON. Zmianę formatu i podpięcie GUI obejmuje Task 19.

## Kryteria odbioru

1. Po uruchomieniu JAR-a strona otwiera się pod `/` w przeglądarce na komputerze i telefonie.
2. „Wczytaj przykład” wypełnia edytor. Analiza „Dodania książki” pokazuje 13 kroków, 2 kroki ze słowami kluczowymi oraz ścieżki `2.` i `4.3.`. Pusty scenariusz pokazuje dwa zera i komunikat o braku kroków bez aktora.
3. Eksport pokazuje tekst z numeracją, a głębokość 1 pozostawia kroki główne. Głębokość 2 zachowuje też ich bezpośrednie podkroki.
4. Podczas żądania widać stan przetwarzania. Błędny JSON lub błąd połączenia daje czytelny komunikat i pozostawia wpisaną treść. Dane scenariusza i wyniki są wyświetlane jako tekst.

[Implementacja GUI, Task 18 / #19](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/19) · [Integracja REST, Task 19 / #20](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/20)

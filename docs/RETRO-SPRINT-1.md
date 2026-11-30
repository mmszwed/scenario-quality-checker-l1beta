# Retrospektywa Sprintu 1

Szkic na spotkanie **30 listopada 2026** w ramach [Taska 25](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/26). Obserwacje pochodzą z repozytorium. Zespół potwierdzi wnioski i wybierze, które akcje wdrożyć w Sprincie 2.

## Co zadziałało

- Rozdzieliliśmy model, analizy i REST na osobne PR-y. Końcowa integracja połączyła wszystkie trzy analizy i sprawdziła je testem HTTP z prawdziwą usługą. [PR integracyjny](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/37)
- Java CI sprawdzało build i testy po pushu i w PR-ach. Ręczny workflow opublikował tag `0.1.0` i JAR z tego samego commita. [Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/46195574038) · [Wydanie 0.1.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.1.0)

## Co można poprawić

- Pierwszy PR REST trafił do `main` przed trzema analizami. Poprawne żądanie zwracało wtedy HTTP 503, a działanie API potwierdził dopiero kolejny PR. [Pierwszy PR REST](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/33)
- Zadanie wydania jest zamknięte, ale jego checklista nadal jest pusta i nie ma komentarza z wynikiem demo ani odnośnikami do wydania. Dowody techniczne są na GitHubie, lecz trzeba ich szukać w kilku miejscach. [Zadanie wydania](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/15)

## Propozycje akcji

| Akcja | Proponowany właściciel | Termin | Kryterium zakończenia |
|---|---|---|---|
| Sprawdzić scenariusz od wejścia do wyniku przed zamknięciem integracji | Wykonawca [Taska 19](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/20) | Przed mergem integracji | PR pokazuje działające wywołanie nowych operacji przez REST i wynik widoczny w GUI. |
| Zebrać dowody wydania w jednym miejscu | Scrum Master | Przed zamknięciem [Taska 28](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29) | Issue ma link do tagu, zielonego CI i JAR-a oraz wynik demo i potwierdzenie dostępu prowadzącego. |

Na spotkaniu potwierdźcie akcje, terminy i osoby odpowiedzialne. Dla zaakceptowanych akcji utwórzcie issues powiązane z [Taskiem 26](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/27).

Retrospektywę Sprintu 2 zróbcie po jego odbiorze. Sprawdźcie wtedy, które akcje wdrożono i czy ułatwiły integrację oraz wydanie `0.2.0`.

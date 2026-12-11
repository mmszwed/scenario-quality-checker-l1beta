# Retrospektywa Sprintu 1

Wnioski i ustalenia zespołu po Sprincie 1. [Task 25](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/26)

## Co zadziałało

- Współpraca, wspólne review PR-ów i uruchamianie testów sprawdziły się. Zespół utrzymuje ten sposób pracy w Sprincie 2.
- Rozdzieliliśmy model, analizy i REST na osobne PR-y. Końcowa integracja połączyła wszystkie trzy analizy i sprawdziła je testem HTTP z prawdziwą usługą. [PR integracyjny](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/37)
- Java CI sprawdzało build i testy po pushu i w PR-ach. Ręczny workflow opublikował tag `0.1.0` i JAR z tego samego commita. [Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/46195574038) · [Wydanie 0.1.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.1.0)

## Co można poprawić

- Pierwszy PR REST trafił do `main` przed trzema analizami. Poprawne żądanie zwracało wtedy HTTP 503, a działanie API potwierdził dopiero kolejny PR. [Pierwszy PR REST](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/33)
- Zadanie wydania jest zamknięte, ale jego checklista nadal jest pusta i nie ma komentarza z wynikiem demo ani odnośnikami do wydania. Dowody techniczne są na GitHubie, lecz trzeba ich szukać w kilku miejscach. [Zadanie wydania](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/15)

## Uzgodnione akcje

| Akcja i zadanie | Właściciel | Termin | Kryterium zakończenia |
|---|---|---|---|
| Sprawdzić pełny przepływ GUI → API → wynik. [Task 19](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/20) | Michał Kaczor | Przed mergem integracji | Review potwierdza działanie analizy, eksportu i ograniczania głębokości na uruchomionej aplikacji. [PR #50](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/50) |
| Zebrać dowody wydania w jednym miejscu. [Task 28](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29) | Mateusz Szwed | Przed zamknięciem wydania `0.2.0` | Issue ma linki do tagu, zielonego CI i JAR-a oraz wynik demo i potwierdzenie dostępu prowadzącego. |

Postęp obu akcji śledzimy w [Tasku 26](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/27) i [rejestrze monitorowania Sprintu 2](RETRO-ACTIONS-SPRINT-2.md), który zawiera statusy, dowody oraz brakujące potwierdzenia.

Retrospektywę Sprintu 2 zróbcie po jego odbiorze. Sprawdźcie wtedy, które akcje wdrożono i czy ułatwiły integrację oraz wydanie `0.2.0`.

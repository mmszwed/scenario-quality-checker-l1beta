# Monitorowanie akcji retrospektywy w Sprincie 2

Stan sprawdzony **11 grudnia 2026** przez Mateusza Szweda (`mmszwed`), Scrum Mastera. Rejestr realizuje [Task 26 / issue #27](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/27), a źródłem akcji są [uzgodnienia retrospektywy Sprintu 1](RETRO-SPRINT-1.md). Nie dopisujemy nowych ustaleń ani nie zastępujemy konkretnych zadań ogólnym issue monitorującym.

## Akcje i odpowiedzialność

Obie akcje mają istniejące, osobne zadania w [milestone Sprint 2](https://github.com/mmszwed/scenario-quality-checker-l1beta/milestone/2). Potwierdzono przypisania na GitHubie; nie tworzono duplikatów.

| Akcja z retrospektywy | Zadanie i właściciel | Termin z retrospektywy | Status na 11 grudnia | Wynik / przyczyna niewykonania |
|---|---|---|---|---|
| A1. Sprawdzić pełny przepływ GUI → API → wynik | [#20 — integracja REST i GUI](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/20), Michał Kaczor (`MKaczor24`) | Przed mergem integracji | **Wykonana**, #20 zamknięte | PR #50 ma review zatwierdzone przed scaleniem, potwierdzające eksport i ograniczanie głębokości. Recenzent `mmszwed` uzupełnił 11 grudnia potwierdzenie, że sprawdził również analizę scenariusza przez GUI i wyświetlenie jej wyników. Szczegóły dowodów poniżej. |
| A2. Zebrać dowody wydania w jednym miejscu | [#29 — wydanie 0.2.0 i demo](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29), Mateusz Szwed (`mmszwed`) | Przed zamknięciem wydania `0.2.0` | **W toku**, #29 otwarte | Nie opublikowano jeszcze wydania `0.2.0`. Issue #29 nie zawiera wyniku końcowego demo ani potwierdzenia dostępu prowadzącego. Istniejące CI i artefakty są dowodem technicznym, ale nie zastępują tych potwierdzeń. |

## Dowody A1 — pełny przepływ GUI / API

- [PR #50](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/50) połączył GUI z kontraktem eksportu JSON i ujednolicił obsługę błędnego `maxDepth`.
- [Review Mateusza Szweda](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/50#pullrequestreview-6211098630), zatwierdzone 6 grudnia o 15:04:50 czasu polskiego, potwierdza wyświetlanie eksportu w GUI, ograniczanie głębokości, HTTP 400, przewijanie na niskim ekranie oraz 88 przechodzących testów. PR scalono o 15:05:02, czyli po tym review.
- **Uzupełnienie z 11 grudnia:** Mateusz Szwed potwierdził przy aktualizacji tego rejestru, że podczas sprawdzania GUI uruchamiał także analizę scenariusza i sprawdzał wyświetlenie wyników. To dodatkowe potwierdzenie recenzenta; nie jest cytatem z pierwotnego review i nie zmienia jego historii.
- Zadanie #20 jest zamknięte, przypisane do `MKaczor24` i umieszczone w milestone Sprint 2. Brak zgłoszonej blokady tej akcji na dzień kontroli.

## Dowody i brakujące elementy A2 — wydanie

Na dzień kontroli GitHub udostępnia tylko [wydanie 0.1.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.1.0); nie ma jeszcze wydania `0.2.0`. [Lista wydań](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases)

Istnieją już materiały do przyszłego zebrania w #29:

- [Zielone Java CI dla main, commit c5a79e8](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/48167920192).
- [PR #56](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/56) dodaje publikację JAR-a, Javadoc i raportów testów w CI. Nie jest to jeszcze wydanie `0.2.0`; artefakty CI mają ograniczony czas przechowywania.
- Dokumentacja [testów](TESTY.md), [mocków](MOCKITO.md), [Javadoc](JAVADOC.md) i [UML](uml/class-diagram.mmd).

Do zakończenia akcji właściciel #29 ma zebrać w tym issue:

- [ ] link do opublikowanego wydania `0.2.0`, tag zgodny z `pom.xml` oraz JAR;
- [ ] link do zielonego CI dokładnie dla wydawanego commita i jego raportów;
- [ ] wynik rzeczywiście przeprowadzonego końcowego demo GUI i REST;
- [ ] rzeczywiste potwierdzenie dostępu prowadzącego do wyników.

To brakujące dowody i zależność od zadania wydania, a nie stwierdzenie awarii aplikacji. Nie deklarujemy odbioru prowadzącego ani skuteczności akcji, zanim zostaną potwierdzone. Termin akcji to zakończenie wydania; nie dodajemy nowej daty bez ustalenia zespołu.

## Dziennik monitorowania

| Data kontroli | Sprawdzenie i wynik | Blokada / następny krok |
|---|---|---|
| 2026-12-11 | Zweryfikowano dwie akcje z retrospektywy, właścicieli, milestone Sprint 2, review i scalenie #50, stan #20 / #29, listę wydań oraz ostatnie przebiegi CI. Uzupełniono potwierdzenie ręcznej analizy przez GUI od `mmszwed`. A1: wykonana. A2: w toku. | A2 czeka na wydanie i dowody z #29. Przy finalizacji #29 trzeba zaktualizować ten rejestr oraz #27. |

To zapis jednej rzeczywistej kontroli, nie deklaracja regularnego monitorowania we wcześniejszych dniach. Kolejne kontrole dopisujemy z faktyczną datą, wynikiem i źródłami. Jeżeli przy zamknięciu sprintu akcja nadal nie będzie wykonana, zapisujemy przyczynę i dalszą decyzję zamiast oznaczać ją jako ukończoną. Do tego czasu #27 pozostaje otwarte.

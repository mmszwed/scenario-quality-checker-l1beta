# Monitorowanie akcji retrospektywy w Sprincie 2

Stan sprawdzony **11 grudnia 2026** przez Mateusza Szweda (`mmszwed`), Scrum Mastera. Rejestr realizuje [Task 26 / issue #27](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/27), a źródłem akcji są [uzgodnienia retrospektywy Sprintu 1](RETRO-SPRINT-1.md). Nie dopisujemy nowych ustaleń ani nie zastępujemy konkretnych zadań ogólnym issue monitorującym.

## Akcje i odpowiedzialność

Obie akcje mają istniejące, osobne zadania w [milestone Sprint 2](https://github.com/mmszwed/scenario-quality-checker-l1beta/milestone/2). Potwierdzono przypisania na GitHubie; nie tworzono duplikatów.

| Akcja z retrospektywy | Zadanie i właściciel | Termin z retrospektywy | Status na 11 grudnia | Wynik / przyczyna niewykonania |
|---|---|---|---|---|
| A1. Sprawdzić pełny przepływ GUI → API → wynik | [#20 — integracja REST i GUI](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/20), Michał Kaczor (`MKaczor24`) | Przed mergem integracji | **Wykonana**, #20 zamknięte | PR #50 ma review zatwierdzone przed scaleniem, potwierdzające eksport i ograniczanie głębokości. Recenzent `mmszwed` uzupełnił 11 grudnia potwierdzenie, że sprawdził również analizę scenariusza przez GUI i wyświetlenie jej wyników. Szczegóły dowodów poniżej. |
| A2. Zebrać dowody wydania w jednym miejscu | [#29 — wydanie 0.2.0 i demo](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29), Mateusz Szwed (`mmszwed`) | Przed zamknięciem wydania `0.2.0` | **Wykonana technicznie**, #29 pozostaje otwarte na odbiór | Wydanie `0.2.0` opublikowano z JAR-em, Javadoc i raportami; CI i tag wskazują ten sam commit. Demo GUI/REST wykonano, a dostęp prowadzącego potwierdzono. Odnośniki i brak dokładnej sumy BV zapisano w #29. |

## Dowody A1 — pełny przepływ GUI / API

- [PR #50](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/50) połączył GUI z kontraktem eksportu JSON i ujednolicił obsługę błędnego `maxDepth`.
- [Review Mateusza Szweda](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/50#pullrequestreview-6211098630), zatwierdzone 6 grudnia o 15:04:50 czasu polskiego, potwierdza wyświetlanie eksportu w GUI, ograniczanie głębokości, HTTP 400, przewijanie na niskim ekranie oraz 88 przechodzących testów. PR scalono o 15:05:02, czyli po tym review.
- **Uzupełnienie z 11 grudnia:** Mateusz Szwed potwierdził przy aktualizacji tego rejestru, że podczas sprawdzania GUI uruchamiał także analizę scenariusza i sprawdzał wyświetlenie wyników. To dodatkowe potwierdzenie recenzenta; nie jest cytatem z pierwotnego review i nie zmienia jego historii.
- Zadanie #20 jest zamknięte, przypisane do `MKaczor24` i umieszczone w milestone Sprint 2. Brak zgłoszonej blokady tej akcji na dzień kontroli.

## Dowody A2 — opublikowane wydanie

- [Wydanie 0.2.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.2.0) zawiera wykonywalny JAR oraz trwałe paczki `javadoc-0.2.0.zip` i `test-reports-0.2.0.zip`.
- Tag i wersja POM są zgodne: `0.2.0`, commit `8bdf16d181df38d79f3e3585fcda4bd89630352c`. [Zielone CI tego commita](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/48802189408) · [Udana publikacja](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/48802700000).
- [Raport](RELEASE-0.2.0.md) dokumentuje 102 zielone przypadki testowe, 78 metod w 16 klasach, mocki, Javadoc 7 typów i demo: 12 sprawdzeń REST oraz 8 GUI. [Zrzut GUI](release-0.2.0/gui-demo.png).
- API GitHuba potwierdziło dostęp `drmikeman` do repozytorium; Mateusz potwierdził, że to konto prowadzącego. Wyniki w repo, Actions i Releases są dla niego dostępne.
- [Issue #29](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29) zbiera dowody w jednym miejscu. Pozostaje otwarte na formalny wynik odbioru i dokładną sumę BV: tych informacji nie utożsamiamy z wykonaniem technicznego demo ani nie zgadujemy.

Kryterium A2 (zebranie dowodów wydania, demo i dostępu) jest spełnione. Potwierdzenie punktów i BV to osobny punkt odbioru #29.

## Dziennik monitorowania

| Data kontroli | Sprawdzenie i wynik | Blokada / następny krok |
|---|---|---|
| 2026-12-11 | Zweryfikowano dwie akcje z retrospektywy, właścicieli, milestone Sprint 2, review i scalenie #50, stan #20 / #29, listę wydań oraz ostatnie przebiegi CI. Uzupełniono potwierdzenie ręcznej analizy przez GUI od `mmszwed`. A1: wykonana. A2: w toku. | A2 czeka na wydanie i dowody z #29. Przy finalizacji #29 trzeba zaktualizować ten rejestr oraz #27. |

| 2026-12-11, po publikacji | Potwierdzono wydanie 0.2.0, zgodność tagu i POM, zielone CI oraz workflow Release, obecność trzech paczek i wyniki demo. Dostęp konta prowadzącego potwierdzony. A1 i A2: wykonane. | Dowody zebrano w #29. Formalny odbiór i dokładne BV pozostają do uzupełnienia w #29. |

To zapis rzeczywistych kontroli z 11 grudnia, nie deklaracja regularnego monitorowania we wcześniejszych dniach. Kolejne kontrole dopisujemy z faktyczną datą, wynikiem i źródłami. Jeżeli przy zamknięciu sprintu akcja nadal nie będzie wykonana, zapisujemy przyczynę i dalszą decyzję zamiast oznaczać ją jako ukończoną. Po scaleniu tej aktualizacji #27 może zostać zamknięte: obie konkretne akcje mają wynik i dowody. Nie zamyka to formalnego odbioru w #29.

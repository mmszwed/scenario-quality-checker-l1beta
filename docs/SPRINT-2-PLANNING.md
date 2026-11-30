# Planning Sprintu 2

Plan ze stanem na **30 listopada 2026**. Termin końcowy pozostaje do ustalenia. [Task 27](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/28)

## Odbiór Sprintu 1

- Milestone Sprintu 1 jest zamknięty i nie ma w nim otwartych zadań. PR wydaniowy został scalony, a tag `0.1.0`, `main` i wersja w `pom.xml` zgadzają się dla commita `3bddc7b`. [Milestone Sprint 1](https://github.com/mmszwed/scenario-quality-checker-l1beta/milestone/1) · [PR #43](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/43)
- Java CI na tym commicie i ręczna publikacja przeszły. Wydanie ma JAR, a repo zawiera UML i instrukcję demo. [Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/46195574038) · [Release workflow](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/46195611870) · [JAR w Releases](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.1.0)
- Warto uzupełnić zamknięte issue wydania o wynik demo i potwierdzenie dostępu prowadzącego. Checklista nadal jest nieodhaczona. [Task 14](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/15)

## Zakres Sprintu 2

Na milestone są wszystkie **14 zaplanowanych zadań (#16–#29)**. Na publicznej tablicy są widoczne wszystkie te issues, ale tablica ma tylko widok `View 1` bez filtra. Na planningu dodajcie widok **Sprint 2** z filtrem `milestone:"Sprint 2"` i potwierdźcie dostęp prowadzącego. [Milestone Sprint 2](https://github.com/mmszwed/scenario-quality-checker-l1beta/milestone/2) · [Tablica projektu](https://github.com/users/mmszwed/projects/4/views/1)

Plan obejmuje eksport, ograniczenie głębokości, GUI i integrację REST, a także DoD, testy, mocki, Javadoc 7 typów, UML, retrospektywę i wydanie `0.2.0`. Próg 20 metod w co najmniej 2 klasach ma mocny punkt wyjścia: w pięciu klasach testów modelu i analiz jest 35 zadeklarowanych metod testowych, licząc każdą metodę parametryzowaną raz. Task 20 powinien potwierdzić, które metody spełniają kryteria, i uzupełnić testy nowych funkcji. Osobno trzeba wykazać 10 weryfikowanych wywołań z mockami w Tasku 21. [Pełna punktacja i zadania](SPRINT-2.md)

### Zakres GUI i punktacja

Wdrażamy jeden responsywny ekran do analizy scenariusza JSON, eksportu tekstu i ograniczania głębokości. Stronę i API obsługuje ta sama aplikacja Spring Boot. Szczegóły i kryteria odbioru są w [Tasku 18](tasks-sprint2/18-gui.md). Z wyceny w Excelu wynika **6,5 BV**. Wartość GUI pozostaje nieustalona. Do progu **7 BV** nadal potrzeba **0,5 BV** z GUI lub innej zaakceptowanej pozycji.

## Przydział zadań

Scrum Master prowadzi zadania organizacyjne, a Michał bierze GUI i powiązaną integrację. Dwa pozostałe pakiety wylosowano między Julię i Patryka. Podział wyrównuje estymowany nakład na **11 h na osobę**. BV opisuje funkcje produktu, a zadania testowe, dokumentacyjne i organizacyjne uwzględniamy według godzin.

| Osoba | Taski | Godziny | BV nowych funkcji |
|---|---|---:|---:|
| mmszwed | 17 zakres GUI, 25 retrospektywa, 26 monitorowanie, 27 planning, 28 wydanie | 11 h | — |
| MKaczor24 | 18 GUI, 19 integracja REST, 23 UML | 11 h | Do ustalenia |
| CzupakCzupak | 15 eksport, 21 mocki, 22 Javadoc | 11 h | 1,5 |
| CeaNode | 16 ograniczenie głębokości, 20 testy jednostkowe, 24 CI i regresja | 11 h | 1 |

Na spotkaniu przejdźcie [szkic retrospektywy](RETRO-SPRINT-1.md), ustalcie datę końcową i sprawdźcie, czy zaakceptowane akcje wymagają korekty estymat lub przydziałów.

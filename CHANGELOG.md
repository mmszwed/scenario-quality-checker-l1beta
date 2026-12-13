# Changelog

## 0.2.0 — Sprint 2, 2026-12-11

- Zachowano trzy analizy scenariuszy i wzorzec Visitor ze Sprintu 1; dodano eksport tekstu z numeracją oraz ograniczanie głębokości bez zmiany oryginału.
- Udostępniono GUI w aplikacji Spring Boot i ujednolicono jego kontrakty REST, w tym eksport JSON oraz odpowiedzi HTTP 400.
- Uzupełniono testy z mockami, Javadoc 7 typów, UML i publikowanie trzech artefaktów CI; zestaw ma 102 przechodzące przypadki testowe.
- Opublikowano [wydanie 0.2.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.2.0) z JAR-em, dokumentacją Javadoc i raportami testów; tag i zielone CI odpowiadają commitowi `8bdf16d`.
- Task 28 — przygotowano JAR 0.2.0, README i demo Sprintu 2. Na gotowym JAR-ze wykonano 12 sprawdzeń REST i 8 GUI, zapisano wyniki i zrzut ekranu. [Raport](docs/RELEASE-0.2.0.md) · [Issue #29](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29)

## 2026-12-11 — Monitorowanie akcji retrospektywy

- Task 26 — Mateusz Szwed powiązał dwie akcje retrospektywy z istniejącymi zadaniami Sprintu 2, zweryfikował właścicieli i zapisał status na dzień kontroli. Rejestr zawiera dowody wykonania sprawdzenia GUI/API oraz brakujące elementy zebrania dowodów wydania `0.2.0`; nie deklaruje zakończenia otwartego zadania wydania. [Rejestr](docs/RETRO-ACTIONS-SPRINT-2.md) · [Issue #27](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/27)

## 2026-12-08 — Weryfikacja CI Sprintu 2

- Task 24 — Julia Wnukiewicz zaktualizowała `java-ci.yml`. Pipeline wykonuje kompilację, testy, pakowanie aplikacji i generowanie Javadoc. Dodano publikowanie artefaktów: JAR, Javadoc i raportów testowych. Lokalnie zweryfikowano działanie aplikacji z JAR-a, GUI, analiz scenariuszy i logowania SLF4J. Wszystkie testy zakończyły się powodzeniem. [Issue #25](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/25)

## 2026-12-08 - Dokumentacja Sprintu 2

- Task 23 — Michał Kaczor zaktualizował diagram klas `docs/uml/class-diagram.mmd` i PNG do końcowej aplikacji: eksport, ograniczanie głębokości, `ExportResponse`, kontrolery REST i wzorzec Visitor z czterema implementacjami. [Issue #24](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/24)

## 2026-12-07 - Testy z mockami i Javadoc Sprintu 2

- Patryk Czupak dodał dokumenty na finalne oddanie: [testy](docs/TESTY.md), [testy z mockami](docs/MOCKITO.md) i [Javadoc](docs/JAVADOC.md). [PR #54](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/54)

- Task 21 - Patryk Czupak dodał 14 testów z mockami (JUnit 5 i Mockito) w 5 klasach `*MockTest`, obejmujących analizę, eksport i ograniczanie głębokości: poprawne wyniki, puste wyniki i błędy zależności. Metody statyczne są mockowane przez `mockStatic`. [Issue #22](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/22), [PR #53](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/53)

- Task 22 - Patryk Czupak uzupełnił Javadoc dla 7 typów: `Scenario`, `Step`, `ScenarioVisitor`, `StepCounter`, `MissingActorVisitor`, `ScenarioDepthLimiter` i `ScenarioDepthController`. Dokumentacja generuje się w fazie `package` i jest dostępna w CI jako artefakt `javadoc`. [Issue #23](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/23), [PR #54](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/54)

## 2026-12-06 — Testy Sprintu 2

- Task 20 — Julia Wnukiewicz zweryfikowała testy jednostkowe i integracyjne. Projekt zawiera 11 klas testowych i 64 metody testowe, w tym 48 metod testów jednostkowych w 7 klasach. Wszystkie 88 przypadków testowych zakończyły się powodzeniem. [Issue #21](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/21)

## 2026-12-06 — Retrospektywa Sprintu 1

- Task 25 — Mateusz Szwed omówił z zespołem współpracę, wspólne review PR-ów i uruchamianie testów. Zespół ustalił, że utrzyma te praktyki, sprawdzi pełny przepływ GUI → API → wynik przed scaleniem integracji i zbierze dowody wydania w jednym miejscu. Mateusz zapisał ustalenia, właścicieli akcji i kryteria ich zakończenia. [Retrospektywa](docs/RETRO-SPRINT-1.md) · [Issue #26](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/26)

## 2026-12-06 - Implementacja Sprintu 2

- Task 19 — Michał Kaczor ujednolicił REST: eksport `POST /api/scenarios/export` zwraca JSON z polem `text` zamiast `text/plain`, a błędne `maxDepth` w `POST /api/scenarios/depth-limit` zwraca HTTP 400 z tym samym mechanizmem co analiza. GUI czyta pole `text` z eksportu. Zaktualizowano testy eksportu i README (eksport oraz nowa sekcja ograniczania głębokości). [Issue #20](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/20)

## 2026-12-03 - Implementacja Sprintu 2

- Task 18 — Michał Kaczor dodał prosty interfejs użytkownika w `src/main/resources/static/` (HTML, CSS i JavaScript bez buildu), serwowany pod `/` z tego samego JAR-a. Ekran obsługuje wczytanie przykładu „Dodanie książki”, analizę z licznikami i listą kroków bez aktora, eksport tekstu z kopiowaniem, ograniczanie głębokości z kopiowaniem JSON oraz komunikaty o błędach bez utraty treści edytora. [Issue #19](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/19)

## 2026-12-01 - Implementacja Sprintu 2

- Task 17 — Mateusz Szwed rozpisał układ GUI, integrację ze Spring Boot i kryteria odbioru. [Zakres GUI](docs/gui-scope.md) · [Issue #18](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/18)

- Task 16 - Julia Wnukiewicz dodała `ScenarioDepthLimiter`, który tworzy kopię scenariusza z ograniczoną głębokością zagnieżdżenia bez modyfikowania oryginalnego obiektu. Udostępniono funkcjonalność przez endpoint REST `POST /api/scenarios/depth-limit` z parametrem `maxDepth`. Dodano testy jednostkowe i integracyjne obejmujące poziomy 1, 2 i 3, głębokość większą od drzewa, wartości niepoprawne oraz niezależność kopii. Wszystkie 87 testów przechodzi poprawnie. [Issue #17](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/17)

## 2026-11-30 - Implementacja Sprintu 2

- Task 15 - Patryk Czupak dodał `NumberedTextExporter`, wizytatora eksportującego scenariusz do tekstu z numeracją kroków (np. `4.3.`) na każdym poziomie zagnieżdżenia, oraz endpoint `POST /api/scenarios/export` zwracający `text/plain`. Dodano testy: pusty scenariusz, jeden poziom, cztery poziomy zagnieżdżenia i wywołanie REST, a w README przykład eksportu. [Issue #16](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/16)

## 2026-11-30 - Review Sprintu 1 i planowanie Sprintu 2

- Task 27 - Mateusz Szwed przeprowadził z zespołem review Sprintu 1, omówił napotkane problemy i zaplanował Sprint 2: uporządkował backlog, przypisał zadania i estymaty oraz odnotował brakujące BV do progu 7. [Issue #28](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/28), [PR #44](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/44)

## 2026-11-28 — Wersja 0.1.0

- Task 14 — Mateusz Szwed przygotował wersję Sprintu 1 z trzema analizami przez REST API, paczką JAR, Javadoc i diagramem UML. Instrukcja demo obejmuje pusty i zagnieżdżony scenariusz. [Issue #15](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/15)

## 2026-11-28 — Dokumentacja Sprintu 1

- Task 13 — Michał Kaczor uzupełnił `README.md` o wymagania, budowanie, testowanie, uruchomienie, notację scenariuszy, przykład „Dodanie książki” z wynikiem API, opis logowania oraz linki do CI i dokumentacji. Scenariusz z przykładu zapisano w `docs/examples/dodanie-ksiazki.json`. [Issue #14](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/14)

## 2026-11-27 — Dokumentacja Sprintu 1

- Task 12 - Julia Wnukiewicz dodała diagram UML przedstawiający strukturę najważniejszych klas i interfejsów projektu oraz zastosowanie wzorca projektowego Visitor. Diagram zapisano w formatach PNG i Mermaid w `docs/uml/` oraz podlinkowano w `README.md`.

## 2026-11-24 — Implementacja Sprintu 1

- Task 11 — Michał Kaczor dodał logowanie SLF4J: INFO dla startu i wyniku analizy w kontrolerze; DEBUG dla szczegółów scenariusza, wyników `StepCounter`, `KeywordStepCounter` i `MissingActorVisitor`, kroków bez aktora oraz odrzuconych wejść w `ScenarioRequestMapper`. Domyślny poziom `pl.sqc` ustawiono na INFO i opisano zmianę w README. [Issue #12](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/12)

## 2026-11-22 — Implementacja Sprintu 1

- Task 10 - Patryk Czupak dodał generowanie Javadoc podczas `mvn package` i publikowanie dokumentacji jako artefaktu CI. Udokumentowano `AnalysisResult`, `ScenarioAnalyzer`, `MissingActorVisitor`, `ScenarioAnalysisController` oraz brakujące pola i metody w licznikach kroków i `StepKeywords`. [Issue #11](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/11)
- Task 9 — Julia Wnukiewicz skonfigurowała GitHub Actions uruchamiane automatycznie po `push` i `pull_request`. Dodano pipeline Maven obejmujący kompilację, uruchamianie testów, budowanie wykonywalnego JAR oraz publikowanie go jako artefaktu workflow.

## 2026-11-21 — Implementacja Sprintu 1

- Task 8 — Julia Wnukiewicz dodała `MissingActorVisitor` wykrywający kroki bez aktora, uwzględniający aktorów z nagłówka (również systemowego) i zagnieżdżenia. Dodano testy jednostkowe. [Issue #9](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/9)
- Task 5 — Mateusz Szwed podpiął trzy analizy z Tasków 6–8 pod endpoint `POST /api/scenarios/analyze` i sprawdził rzeczywiste wyniki w testach integracyjnych. [Issue #6](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/6)

## 2026-11-20 — Implementacja Sprintu 1

- Task 6 — Michał Kaczor dodał `StepCounter`, wizytatora liczącego wszystkie kroki na każdym poziomie zagnieżdżenia, oraz testy: pusty, płaski, zagnieżdżony scenariusz. [Issue #7](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/7)
- Task 7 - Patryk Czupak dodał `KeywordStepCounter`, wizytatora liczącego kroki zaczynające się od `IF`, `ELSE` i `FOR EACH`, oraz `StepKeywords` do rozpoznawania i usuwania słowa kluczowego z początku kroku. [Issue #8](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/8)

## 2026-11-18 — Implementacja Sprintu 1

- Task 2 — Michał Kaczor przygotował projekt Java/Maven, wykonywalny JAR, endpoint `GET /api/health` i testy uruchomienia. [PR #30](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/30)
- Task 3 — Julia Wnukiewicz uzupełniła `.gitignore` o reguły ignorowania artefaktów kompilacji, lokalnych plików IDE, `.DS_Store` i lokalnych plików środowiskowych. [PR #31](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/31)
- Task 4 — Patryk Czupak dodał model scenariusza, wzorzec Visitor i testy przejścia przez zagnieżdżone kroki. [PR #32](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/32)
- Task 5 — Mateusz Szwed przygotował endpoint `POST /api/scenarios/analyze`, mapowanie JSON, walidację wejścia, testy integracyjne i przykład w README. [Issue #6](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/6)

## 2026-11-17 — Plan Sprintu 2

- Rozpisano dokończenie funkcji produktu oraz GUI na Sprint 2.
- Dodano zadania testów jednostkowych, mocków, Javadoc 7 typów i retrospektywy.
- Sprawdzono pokrycie punktacji dla 4 osób; próg 7 BV wymaga uzgodnienia brakującego BV z prowadzącym.
- Plan nie rozpoczyna Sprintu 2 ani nie zmienia zadań Sprintu 1.

## 2026-11-16 — Przygotowanie Sprintu 1

W ramach prac Scrum Mastera:

- Przygotowano zakres Sprintu 1 dla 4 osób: 4 BV i 14 tasków z estymatami.
- Rozpisano checklisty, kryteria odbioru, zależności i nazwy branchy.
- Dodano backlog pozostałych funkcji z Excela i podsumowanie punktacji.
- Uzupełniono początkowe README projektu.

Pakiet startowy: [PR #1](https://github.com/mmszwed/scenario-quality-checker-l1beta/pull/1), branch `chore/initial-sprint`. Implementacja aplikacji pozostaje w zadaniach sprintu.

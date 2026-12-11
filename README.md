# Scenario Quality Checker

Narzędzie do analizy scenariuszy wymagań funkcjonalnych. Analityk opisuje wymagania scenariuszem, a aplikacja zlicza kroki, wskazuje kroki ze słowami kluczowymi i kroki, w których brakuje aktora. Wyniki są dostępne przez REST API, więc można je zintegrować z innymi narzędziami. Projekt zespołowy, zespół: 4 osoby.

Wersja `0.2.0` zachowuje trzy analizy Sprintu 1 i dodaje GUI, eksport tekstu z numeracją oraz ograniczanie głębokości scenariusza. [Wydanie 0.2.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.2.0) · [Raport weryfikacji](docs/RELEASE-0.2.0.md) · [Demo Sprintu 2](docs/demo-sprint-2.md)

**Linki:** [Zadania i kryteria odbioru Sprintu 1](docs/SPRINT-1.md) · [Plan Sprintu 2](docs/SPRINT-2.md) · [Tablica projektu](https://github.com/users/mmszwed/projects/4/views/1) · [Historia zmian](CHANGELOG.md) · [GitHub Actions (CI)](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/workflows/java-ci.yml)

## Wymagania

- Java 21
- Maven 3.9 lub nowszy

## Budowanie i testowanie

```sh
mvn clean verify
```

Polecenie uruchamia testy i buduje wykonywalny JAR w `target/scenario-quality-checker-0.2.0.jar`. Samo uruchomienie testów: `mvn test`.

## Uruchomienie

```sh
mvn spring-boot:run
```

albo zbudowanym JAR-em:

```sh
java -jar target/scenario-quality-checker-0.2.0.jar
```

Aplikacja nasłuchuje na porcie `8080`. Sprawdzenie, czy działa:

```sh
curl http://localhost:8080/api/health
```

Oczekiwana odpowiedź: `{"status":"UP"}`.

Gotowy przebieg prezentacji wersji `0.2.0` znajdziesz w [instrukcji demo Sprintu 2](docs/demo-sprint-2.md). [Demo Sprintu 1](docs/demo-sprint-1.md) pozostaje historyczną instrukcją dla `0.1.0`.

## GUI i endpointy

Po uruchomieniu JAR-a otwórz **http://localhost:8080/**. GUI i API działają w tej samej aplikacji — nie trzeba uruchamiać osobnego frontendu. Kliknij **Wczytaj przykład**, następnie **Analizuj**, **Eksportuj tekst** lub ustaw maksymalną głębokość i kliknij **Ogranicz głębokość**. Możesz też wkleić własny scenariusz JSON.

| Metoda | Endpoint | Wynik |
|---|---|---|
| GET | `/api/health` | Stan aplikacji: `{"status":"UP"}` |
| POST | `/api/scenarios/analyze` | Liczba kroków, słowa kluczowe i kroki bez aktora |
| POST | `/api/scenarios/export` | JSON z polem `text`, zawierającym tekst z numeracją |
| POST | `/api/scenarios/depth-limit?maxDepth=N` | Kopia scenariusza ograniczona do poziomu N, N ≥ 1 |

Żądania POST przyjmują `Content-Type: application/json`. Niepoprawny scenariusz i błędny `maxDepth` dają HTTP 400. [Dane przykładowe](docs/examples/dodanie-ksiazki.json) i [pełny przebieg demo](docs/demo-sprint-2.md).

## Publikacja wydania

Po scaleniu zmian poczekaj na zielony przebieg **Java CI** dla commita na `main`. Następnie wybierz **Actions → Release → Run workflow**, zostaw branch `main` i kliknij **Run workflow**. Workflow pobierze wersję z `pom.xml`, zbuduje JAR, utworzy tag o tej samej nazwie i opublikuje paczkę w [Releases](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases).

## Notacja scenariuszy

Scenariusz składa się z nagłówka i kroków:

- **Nagłówek** zawiera tytuł, aktorów zewnętrznych (`Aktorzy`) i aktora systemowego (`Aktor systemowy`).
- **Kroki** to kolejne punkty scenariusza. Każdy krok zawiera tekst.
- **Podscenariusze:** krok może mieć kroki podrzędne, na dowolnym poziomie zagnieżdżenia.
- **Słowa kluczowe:** krok może zaczynać się od `IF`, `ELSE` albo `FOR EACH`.

Krok bez aktora to krok, który po ewentualnym usunięciu słowa kluczowego nie zaczyna się od nazwy aktora (zewnętrznego lub systemowego).

Przykład zapisu w dokumentacji:

```
Tytuł: Dodanie książki
Aktorzy: Bibliotekarz
Aktor systemowy: System

- Bibliotekarz wybiera opcje dodania nowej pozycji książkowej
- Wyświetla się formularz.
- Bibliotekarz podaje dane książki.
- IF: Bibliotekarz pragnie dodać egzemplarze książki
  - Bibliotekarz wybiera opcję definiowania egzemplarzy
  - System prezentuje zdefiniowane egzemplarze
  - FOR EACH egzemplarz:
    - Bibliotekarz wybiera opcję dodania egzemplarza
    - System prosi o podanie danych egzemplarza
    - Bibliotekarz podaje dane egzemplarza i zatwierdza.
    - System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.
- Bibliotekarz zatwierdza dodanie książki.
- System informuje o poprawnym dodaniu książki.
```

## Przykład: „Dodanie książki”

Powyższy scenariusz w formacie JSON znajduje się w [docs/examples/dodanie-ksiazki.json](docs/examples/dodanie-ksiazki.json). Wywołanie API:

```sh
curl -X POST http://localhost:8080/api/scenarios/analyze \
  -H 'Content-Type: application/json' \
  --data @docs/examples/dodanie-ksiazki.json
```

Oczekiwana odpowiedź HTTP 200:

```json
{
  "stepCount": 13,
  "keywordStepCount": 2,
  "missingActorSteps": [
    {"path": "2.", "text": "Wyświetla się formularz."},
    {"path": "4.3.", "text": "FOR EACH egzemplarz:"}
  ]
}
```

- `stepCount` — 13 kroków: 6 głównych i 7 w podscenariuszach.
- `keywordStepCount` — 2 kroki zaczynające się od słowa kluczowego: `IF` i `FOR EACH`.
- `missingActorSteps` — 2 kroki bez aktora. Krok `4.3.` zawiera tylko słowo kluczowe i `egzemplarz:`, więc po jego usunięciu nie zaczyna się od aktora.

## REST API — krótki przykład

Minimalny scenariusz z jednym krokiem podrzędnym:

```sh
curl -X POST http://localhost:8080/api/scenarios/analyze \
  -H 'Content-Type: application/json' \
  -d '{
    "title": "Dodanie książki",
    "actors": ["Bibliotekarz"],
    "systemActor": "System",
    "steps": [
      {"text": "IF: Bibliotekarz dodaje książkę", "subSteps": [
        {"text": "Wyświetla się formularz"}
      ]}
    ]
  }'
```

Odpowiedź HTTP 200:

```json
{
  "stepCount": 2,
  "keywordStepCount": 1,
  "missingActorSteps": [
    {"path": "1.1.", "text": "Wyświetla się formularz"}
  ]
}
```

Zasady wejścia:

- Pola `title`, `systemActor` oraz `text` każdego kroku wymagają niepustego tekstu.
- Pominięte lub równe `null` listy `actors`, `steps` i `subSteps` są traktowane jako puste.
- Niepoprawne dane JSON zwracają HTTP 400. Odpowiedź nie zawiera opisu przyczyny, ta jest widoczna w logach `DEBUG` (zob. sekcja Logowanie).

## Eksport scenariusza do tekstu z numeracją

Endpoint `POST /api/scenarios/export` przyjmuje ten sam JSON co analiza i zwraca odpowiedź JSON (`application/json`) z polem `text`. Pole zawiera scenariusz jako tekst z numeracją: kroki są numerowane od 1 na każdym poziomie, z kropką na końcu, a kroki podrzędne zachowują numer rodzica, np. `4.3.`. Każdy poziom zagnieżdżenia ma dodatkowe wcięcie o dwie spacje. Kolejność i tekst kroków się nie zmieniają.

```sh
curl -X POST http://localhost:8080/api/scenarios/export \
  -H 'Content-Type: application/json' \
  --data @docs/examples/dodanie-ksiazki.json
```

Odpowiedź HTTP 200 (pole `text` w formie czytelnej, np. po `jq -r .text`):

```
Tytuł: Dodanie książki
Aktorzy: Bibliotekarz
Aktor systemowy: System

1. Bibliotekarz wybiera opcje dodania nowej pozycji książkowej
2. Wyświetla się formularz.
3. Bibliotekarz podaje dane książki.
4. IF: Bibliotekarz pragnie dodać egzemplarze książki
  4.1. Bibliotekarz wybiera opcję definiowania egzemplarzy
  4.2. System prezentuje zdefiniowane egzemplarze
  4.3. FOR EACH egzemplarz:
    4.3.1. Bibliotekarz wybiera opcję dodania egzemplarza
    4.3.2. System prosi o podanie danych egzemplarza
    4.3.3. Bibliotekarz podaje dane egzemplarza i zatwierdza.
    4.3.4. System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.
5. Bibliotekarz zatwierdza dodanie książki.
6. System informuje o poprawnym dodaniu książki.
```

Scenariusz bez kroków daje sam nagłówek. Niepoprawne dane zwracają HTTP 400, tak jak przy analizie.

## Ograniczenie głębokości scenariusza

Endpoint `POST /api/scenarios/depth-limit?maxDepth=N` przyjmuje scenariusz w JSON i zwraca jego uproszczoną kopię, w której kroki na poziomie `N` nie mają podscenariuszy. Oryginał się nie zmienia. `maxDepth = 1` zostawia kroki najwyższego poziomu bez podscenariuszy, `maxDepth = 2` dodaje ich bezpośrednie podscenariusze, również bez własnych podscenariuszy.

```sh
curl -X POST "http://localhost:8080/api/scenarios/depth-limit?maxDepth=2" \
  -H 'Content-Type: application/json' \
  --data @docs/examples/dodanie-ksiazki.json
```

Odpowiedź HTTP 200 to scenariusz w tym samym formacie JSON. `maxDepth` musi być liczbą całkowitą co najmniej 1. Inne wartości, a także niepoprawny scenariusz, zwracają HTTP 400.

## Logowanie

Aplikacja loguje przez SLF4J (Logback). Domyślny poziom dla pakietu `pl.sqc` to `INFO`, ustawiony w `src/main/resources/application.properties`.

- `INFO` — start i koniec każdej analizy: tytuł scenariusza, liczba kroków, kroków ze słowem kluczowym i kroków bez aktora.
- `DEBUG` — dodatkowo aktorzy, aktor systemowy, wyniki poszczególnych analiz, kroki bez aktora i powód odrzucenia wejścia.

Aby zobaczyć logi `DEBUG`, uruchom aplikację z parametrem:

```sh
mvn spring-boot:run -Dspring-boot.run.arguments=--logging.level.pl.sqc=DEBUG
```

albo dla gotowego JAR-a:

```sh
java -jar target/scenario-quality-checker-0.2.0.jar --logging.level.pl.sqc=DEBUG
```

## Dokumentacja i CI

- **Javadoc:** generuje się podczas `mvn package` w `target/reports/apidocs` (start: `index.html`). W CI jest dostępny jako artefakt `javadoc`.
- **CI:** workflow [Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/workflows/java-ci.yml) uruchamia się po `push` i `pull_request`. Buduje projekt, uruchamia testy oraz publikuje JAR, Javadoc i raporty Surefire jako artefakty (przechowywane 7 dni). Wydanie `0.2.0` udostępnia także trwałe paczki Javadoc i raportów w Releases.
- **Diagram klas UML** przedstawia strukturę klas projektu oraz zastosowanie wzorca Visitor:

![Diagram UML](docs/uml/class-diagram.png)

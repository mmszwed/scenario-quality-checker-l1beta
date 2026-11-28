# Demo Sprintu 1

Pokaż na wersji `0.1.0`, jak API liczy kroki, rozpoznaje słowa kluczowe i wskazuje kroki bez aktora.

## Uruchom aplikację

Potrzebujesz Javy 21, Mavena 3.9 lub nowszego i terminala w katalogu głównym repozytorium. Jeśli masz już JAR pobrany z CI, możesz przejść od razu do uruchomienia go przez `java -jar`, podając ścieżkę do pobranego pliku.

```sh
mvn clean verify
java -jar target/scenario-quality-checker-0.1.0.jar
```

Zostaw aplikację uruchomioną. W drugim terminalu, również w katalogu głównym repozytorium, sprawdź:

```sh
curl -fsS http://localhost:8080/api/health
```

Oczekiwany wynik to `{"status":"UP"}`.

## Pokaż dwa przykłady

**1. Pusty scenariusz.** Pokaż, że brak kroków to prawidłowe wejście.

```sh
curl -sS -i http://localhost:8080/api/scenarios/analyze \
  -H 'Content-Type: application/json' \
  --data '{"title":"Pusty scenariusz","systemActor":"System","steps":[]}'
```

Oczekiwany status to HTTP 200.

```json
{"stepCount":0,"keywordStepCount":0,"missingActorSteps":[]}
```

**2. Zagnieżdżony scenariusz „Dodanie książki”.** Pokaż [plik wejściowy](examples/dodanie-ksiazki.json), w tym kroki pod `IF` i `FOR EACH`, a następnie wyślij go do API:

```sh
curl -sS -i http://localhost:8080/api/scenarios/analyze \
  -H 'Content-Type: application/json' \
  --data-binary @docs/examples/dodanie-ksiazki.json
```

Oczekiwany status to HTTP 200.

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

Zwróć uwagę na `4.3.`. Po pominięciu `FOR EACH` krok zaczyna się od „egzemplarz:”, więc aplikacja oznacza go jako krok bez aktora.

## Pokaż dowody odbioru

Otwórz [diagram klas UML](uml/class-diagram.png), Javadoc z `target/reports/apidocs/index.html` lub z artefaktu `javadoc` oraz [GitHub Actions](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/workflows/java-ci.yml) z udanym buildem. Przy odbiorze pokaż tag `0.1.0`, odpowiadający mu commit i JAR w Releases. Tag i paczkę publikuje [ręczny workflow Release](../README.md#publikacja-wydania).

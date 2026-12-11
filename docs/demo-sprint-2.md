# Demo Sprintu 2 — wersja 0.2.0

## Uruchomienie gotowego JAR-a

Pobierz `scenario-quality-checker-0.2.0.jar` z [Releases](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.2.0). Potrzebujesz Javy 21 lub nowszej:

```sh
java -jar scenario-quality-checker-0.2.0.jar
```

Przy budowaniu ze źródeł: `mvn clean verify`, następnie `java -jar target/scenario-quality-checker-0.2.0.jar`.

Otwórz `http://localhost:8080/`. W osobnym terminalu sprawdź:

```sh
curl -fsS http://localhost:8080/api/health
```

Oczekiwane: `{"status":"UP"}`. Gdy port 8080 jest zajęty, dodaj `--server.port=18089` i zmień adresy poniżej na ten port.

## GUI: analiza, eksport, głębokość

1. Kliknij **Wczytaj przykład**, potem **Analizuj**. Wynik: **13 kroków**, **2 ze słowem kluczowym** i **2 bez aktora**, o ścieżkach `2.` i `4.3.`. Przykład zawiera trzy poziomy zagnieżdżenia.
2. Kliknij **Eksportuj tekst**. Wynik ma nagłówek i pełną numerację, m.in. `4.3.4.`.
3. Ustaw maksymalną głębokość na **2**, kliknij **Ogranicz głębokość**. Wynik zachowuje poziomy 1 i 2, bez kroków poziomu 3. Oryginał w edytorze nie zmienia się.
4. Wklej `{"title":"Pusty","systemActor":"System","steps":[]}` i analizuj. Wynik: 0 kroków, 0 słów kluczowych, bez brakujących aktorów. Eksport pustego scenariusza zawiera sam nagłówek.
5. Sprawdź słowa kluczowe na scenariuszu:

```json
{"title":"Słowa","actors":["Anna"],"systemActor":"System","steps":[
  {"text":"IF Anna wybiera opcję"},
  {"text":"ELSE System pokazuje błąd"},
  {"text":"FOR EACH Anna zatwierdza element"}
]}
```

Wynik: 3 kroki, 3 słowa kluczowe, brak kroków bez aktora.

6. Wklej `{` — GUI pokaże komunikat „Niepoprawny JSON”. Dla `{"title":"","systemActor":"System"}` pokaże komunikat o HTTP 400. Głębokość 0 daje komunikat, że musi być całkowita i co najmniej 1.

## REST: te same operacje

Uruchamiaj w katalogu repozytorium:

```sh
curl -sS -i http://localhost:8080/api/scenarios/analyze \
  -H 'Content-Type: application/json' --data-binary @docs/examples/dodanie-ksiazki.json

curl -sS -i http://localhost:8080/api/scenarios/export \
  -H 'Content-Type: application/json' --data-binary @docs/examples/dodanie-ksiazki.json

curl -sS -i 'http://localhost:8080/api/scenarios/depth-limit?maxDepth=2' \
  -H 'Content-Type: application/json' --data-binary @docs/examples/dodanie-ksiazki.json

curl -sS -i 'http://localhost:8080/api/scenarios/depth-limit?maxDepth=0' \
  -H 'Content-Type: application/json' --data-binary @docs/examples/dodanie-ksiazki.json
```

Pierwsze trzy żądania dają HTTP 200; eksport ma format JSON `{ "text": "..." }`. Ostatnie żądanie daje HTTP 400. Błędne dane scenariusza również dają HTTP 400 dla każdej operacji POST.

## Logi i dowody

Domyślnie działa INFO. Dodatkowe szczegóły:

```sh
java -jar scenario-quality-checker-0.2.0.jar --logging.level.pl.sqc=DEBUG
```

Pokaż [raport weryfikacji](RELEASE-0.2.0.md), [wyniki REST](release-0.2.0/rest-demo-results.json), [wyniki GUI](release-0.2.0/gui-demo-results.json) i [zrzut GUI](release-0.2.0/gui-demo.png). Odbiór prowadzącego i BV zapisujemy osobno w [#29](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29); techniczne demo nie przyznaje punktów.

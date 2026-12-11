# Weryfikacja wydania 0.2.0

[Task 28 / issue #29](https://github.com/mmszwed/scenario-quality-checker-l1beta/issues/29) · [Wydanie](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.2.0) · [Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/workflows/java-ci.yml) · [Instrukcja demo](demo-sprint-2.md)

## Zakres

Zachowano trzy analizy i Visitor ze Sprintu 1. Sprint 2 dostarcza eksport z numeracją, ograniczanie głębokości, GUI z integracją REST, testy, mocki, Javadoc, zaktualizowany UML oraz rejestr akcji retrospektywy. Wersja w `pom.xml`: **0.2.0**. Tag wskazuje scalony commit `8bdf16d181df38d79f3e3585fcda4bd89630352c`, zgodny z wersją POM. [Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/48802189408) i [workflow Release](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/48802700000) dla tego commita zakończyły się sukcesem. Wydanie zawiera JAR oraz trwałe ZIP-y Javadoc i raportów Surefire z tego CI.

## Build i testy kandydata — 11 grudnia 2026

`mvn -B -ntp clean verify` zakończył się **BUILD SUCCESS**. Utworzono wykonywalny `target/scenario-quality-checker-0.2.0.jar` i Javadoc. Lokalna weryfikacja: JDK 25.0.1, Maven 3.10.0, kompilacja dla Javy 21. CI używa JDK 21.

| Dowód | Wynik | Szczegóły |
|---|---|---|
| JUnit / Surefire | 102 przypadki, 0 niepowodzeń, 0 błędów, 0 pominiętych | [Zestawienie testów](TESTY.md) |
| Zadeklarowane metody testowe | 78 metod w 16 klasach; jednostkowe: 62 metody w 12 klasach | Metodę parametryzowaną liczymy raz; próg 20 metod w minimum 2 klasach jest pokryty. |
| Mocki | 14 metod w 5 klasach `*MockTest` | [Lista weryfikowanych interakcji](MOCKITO.md); źródła mają 14 weryfikacji wywołania oraz dodatkowe `never()`. |
| Javadoc | Strony HTML wszystkich 7 wskazanych typów istnieją | [Lista typów](JAVADOC.md), `target/reports/apidocs/index.html` |
| UML | Diagram źródłowy i obraz w repo | [Mermaid](uml/class-diagram.mmd), [PNG](uml/class-diagram.png) |
| SLF4J | Podczas demo wystąpiły komunikaty INFO i DEBUG | Start/koniec analizy, liczniki, brakujący aktorzy, odrzucenie danych. |

Raporty i Javadoc z CI dla wydawanego commita są dostępne przez odnośnik w #29. Kopie ZIP w Releases utrwalają te wyniki niezależnie od 7-dniowej retencji artefaktów CI.

Po publikacji pobrano JAR ponownie: SHA-256 `7e4235be254ef021516dae7947b9f5af6ce221d5781a4c673347b66110913b5b` zgadza się z metadanymi GitHuba. Pobrana aplikacja uruchomiła się, a `/api/health` zwrócił `UP`; proces po sprawdzeniu zamknięto.

## Demo rzeczywiście wykonane na JAR-ze 0.2.0

Uruchomiono gotowy JAR na `127.0.0.1:18089`, z DEBUG dla `pl.sqc`. REST sprawdzono 12 żądaniami, GUI — 8 scenariuszami w istniejącym Google Chrome uruchomionym headless, przez rzeczywistą stronę i jej żądania do lokalnego API. Nie podstawiano odpowiedzi API ani nie instalowano dodatkowych narzędzi.

| Sprawdzenie | Oczekiwany i potwierdzony wynik |
|---|---|
| Pusty scenariusz | HTTP 200, 0 kroków / słów kluczowych / brakujących aktorów; pusty eksport ma sam nagłówek |
| Trzy poziomy „Dodanie książki” | 13 kroków, 2 słowa kluczowe, brakujący aktorzy przy `2.` i `4.3.` |
| IF / ELSE / FOR EACH | 3 słowa kluczowe w 3 krokach |
| Eksport | JSON z polem `text`, nagłówek i numeracja do `4.3.4.` |
| Głębokość 2 | Brak poziomu 3 w wyniku; oryginalny scenariusz zachowany |
| Głębokość 0 | HTTP 400 w REST i czytelny komunikat GUI |
| Puste wymagane pole / błędny JSON | HTTP 400 dla operacji REST, lokalny komunikat niepoprawnego JSON i komunikat HTTP 400 w GUI |

[Surowe wyniki REST](release-0.2.0/rest-demo-results.json) · [Wyniki GUI](release-0.2.0/gui-demo-results.json)

![GUI po analizie, eksporcie i ograniczeniu głębokości](release-0.2.0/gui-demo.png)

## Dostęp i odbiór

11 grudnia API GitHuba potwierdziło dostęp do repozytorium dla konta `drmikeman`; Mateusz potwierdził, że to konto prowadzącego. Wyniki w Actions, repo i Releases dziedziczą dostęp do prywatnego repozytorium.

Mateusz przekazał, że zakres został zaakceptowany i zespół ma osiągnąć maksymalny wynik za BV; planowane oddanie to **poniedziałek 14 grudnia 2026**. Nie podał liczbowej sumy odebranych BV. Raport nie zamienia tego oświadczenia w protokół odbioru ani nie przypisuje samodzielnie oceny 5, punktów czy konkretnej liczby BV. Dokładną sumę i wynik formalnego odbioru należy uzupełnić w #29.

## Akcje retrospektywy

[Rejestr](RETRO-ACTIONS-SPRINT-2.md) dokumentuje A1 (pełny przepływ GUI/API) i A2 (dowody wydania w jednym miejscu). Wynik publikacji, demo i dostęp prowadzącego są zbierane w #29; po publikacji A2 oznaczono jako wykonaną, z odnośnikami w #27 i #29. [Retrospektywa Sprintu 1](RETRO-SPRINT-1.md)

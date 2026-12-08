# Testy

Uruchomienie wszystkich testów:

```
mvn test
```

## Zakres

**Testy jednostkowe** (bez kontekstu Springa):

- model i przejście Visitor,
- analizy: liczenie kroków, słowa kluczowe, kroki bez aktora,
- eksport tekstu z numeracją,
- ograniczanie głębokości,
- wywołania zależności z mockami (5 klas `*MockTest`, opis w [MOCKITO.md](MOCKITO.md)).

**Testy integracyjne** (z kontekstem Springa):

- start aplikacji,
- endpointy REST analizy, eksportu i ograniczania głębokości.

## Liczby po scaleniu mocków

Stan z 2026-12-07.

| Rodzaj | Klasy | Metody testowe | Wykonane przypadki |
|---|---|---|---|
| Jednostkowe (w tym mocki) | 12 | 62 | 77 |
| Integracyjne | 4 | 16 | 25 |
| Razem | 16 | 78 | 102 |

Wynik: 102 przypadki, 0 błędów, 0 niepowodzeń, 0 pominiętych. Przypadków jest więcej niż metod, bo część testów jest parametryzowana.

## CI

[Zielony przebieg Java CI](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/47885987060)

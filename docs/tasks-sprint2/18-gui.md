# Task 18 — Zaimplementować prosty interfejs użytkownika

[Sprint 2 i lista zadań](../SPRINT-2.md)

**Zakres:** plan Sprintu 2 — po zakończeniu Sprintu 1.

Branch: `feature/gui` · Estymata: 6 h.

Wykorzystać API ze Sprintu 1. Eksport i ograniczanie głębokości podpiąć, gdy będą gotowe endpointy z Taska 19. BV GUI pozostaje do potwierdzenia.

- [ ] Dodać stronę startową pod `/`, w zwykłym HTML, CSS i JavaScript, w `src/main/resources/static/`. Spring Boot ma serwować pliki z tego samego JAR-a co API. Do uruchomienia wystarczy `java -jar`.
- [ ] Przygotować jeden czytelny ekran po polsku. Na szerokim ekranie edytor JSON jest po lewej, wyniki po prawej. Na małym ekranie sekcje układają się pod sobą. Użyć spójnych kolorów, dobrego kontrastu, czytelnych etykiet i widocznego fokusu klawiatury.
- [ ] Dodać przyciski **Wczytaj przykład** i **Analizuj**. Pierwszy wypełnia edytor zagnieżdżonym scenariuszem „Dodanie książki”. Drugi wywołuje `POST /api/scenarios/analyze` i pokazuje dwa liczniki oraz listę kroków bez aktora z numeracją i tekstem. Pusta lista ma jasny komunikat.
- [ ] Dodać **Eksportuj tekst** i pole maksymalnej głębokości z przyciskiem **Ogranicz głębokość**. Pokaż zwracany tekst i uproszczony JSON, z możliwością skopiowania wyniku. Operacje wywołują endpointy Spring Boot pod tym samym adresem co strona. Reguły analizy pozostają w Javie.
- [ ] Podczas żądania pokaż stan przetwarzania. Przy błędnym JSON, błędzie API lub braku połączenia wyświetl czytelny komunikat i zachowaj wpisaną treść. Dane scenariusza i odpowiedzi API wyświetlaj jako tekst.
- [ ] Sprawdzić z uruchomionego JAR-a widok na komputerze i telefonie oraz przypadki: pusty scenariusz, „Dodanie książki”, błędny JSON, eksport tekstu i poziomy głębokości 1 i 2.

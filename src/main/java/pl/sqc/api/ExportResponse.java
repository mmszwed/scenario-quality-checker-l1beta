package pl.sqc.api;

/**
 * Odpowiedź endpointu eksportu: scenariusz zapisany jako tekst z numeracją kroków.
 *
 * @param text tekst eksportu, np. {@code "Tytuł: Dodanie książki\n..."}
 */
public record ExportResponse(String text) {
}

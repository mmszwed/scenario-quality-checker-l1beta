package pl.sqc.export;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.sqc.model.Scenario;
import pl.sqc.model.ScenarioVisitor;
import pl.sqc.model.Step;
import pl.sqc.model.StepPath;

/**
 * Eksportuje scenariusz do tekstu z numeracją kroków.
 *
 * <p>Tekst zaczyna się nagłówkiem (tytuł, aktorzy, aktor systemowy). Po pustej linii
 * są kroki w kolejności występowania, każdy w osobnej linii. Numeracja na każdym poziomie
 * zaczyna się od 1 i kończy kropką, a kroki podrzędne zachowują prefiks rodzica,
 * np. {@code 4.3.}. Każdy poziom zagnieżdżenia dodaje wcięcie o dwie spacje:
 *
 * <pre>
 * Tytuł: Dodanie książki
 * Aktorzy: Bibliotekarz
 * Aktor systemowy: System
 *
 * 1. Bibliotekarz wybiera opcję
 * 2. IF: Bibliotekarz chce dodać egzemplarze
 *   2.1. System prezentuje egzemplarze
 * </pre>
 */
public final class NumberedTextExporter implements ScenarioVisitor {

    private static final Logger log = LoggerFactory.getLogger(NumberedTextExporter.class);

    /** Wcięcie dodawane na każdym poziomie zagnieżdżenia poniżej kroków głównych. */
    private static final String INDENT = "  ";

    /** Budowany tekst scenariusza. */
    private final StringBuilder text = new StringBuilder();

    /**
     * Zwraca scenariusz jako tekst z numeracją kroków.
     *
     * @param scenario eksportowany scenariusz
     * @return nagłówek i kroki z numeracją; dla scenariusza bez kroków sam nagłówek
     */
    public static String export(Scenario scenario) {
        NumberedTextExporter exporter = new NumberedTextExporter();
        scenario.accept(exporter);
        log.debug("Wyeksportowano scenariusz '{}' do tekstu ({} znaków)", scenario.title(), exporter.text.length());
        return exporter.text.toString();
    }

    /**
     * Zapisuje nagłówek scenariusza i pustą linię oddzielającą go od kroków.
     * Pusta linia pojawia się tylko wtedy, gdy scenariusz ma kroki.
     *
     * @param scenario eksportowany scenariusz
     */
    @Override
    public void visitScenario(Scenario scenario) {
        text.append("Tytuł: ").append(scenario.title()).append('\n');
        text.append("Aktorzy:");
        if (!scenario.actors().isEmpty()) {
            text.append(' ').append(String.join(", ", scenario.actors()));
        }
        text.append('\n');
        text.append("Aktor systemowy: ").append(scenario.systemActor()).append('\n');
        if (!scenario.steps().isEmpty()) {
            text.append('\n');
        }
    }

    /**
     * Zapisuje krok w osobnej linii: wcięcie, numer (np. {@code 4.3.}) i niezmieniony tekst kroku.
     *
     * @param step eksportowany krok
     * @param path położenie kroku w scenariuszu
     */
    @Override
    public void visitStep(Step step, StepPath path) {
        text.append(INDENT.repeat(path.depth() - 1))
                .append(path)
                .append(' ')
                .append(step.text())
                .append('\n');
    }
}

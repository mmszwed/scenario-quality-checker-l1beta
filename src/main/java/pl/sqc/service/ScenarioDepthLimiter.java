package pl.sqc.service;
import org.springframework.stereotype.Service;
import pl.sqc.model.Scenario;
import pl.sqc.model.Step;
import java.util.List;
import java.util.Objects;

/**
 * Usługa ograniczająca głębokość zagnieżdżenia scenariusza.
 *
 * <p>Kroki główne mają poziom 1. Kroki poniżej podanego poziomu są pomijane.
 * Przekazany scenariusz nie jest zmieniany, usługa buduje nowy. Usługa nie ma stanu.
 */
@Service
public class ScenarioDepthLimiter {
    /**
     * Zwraca kopię scenariusza przyciętą do podanej liczby poziomów.
     * Tytuł, aktorzy i aktor systemowy pozostają bez zmian.
     *
     * @param scenario scenariusz do przycięcia
     * @param maxDepth liczba zachowanych poziomów, co najmniej 1; wartość 1 zostawia tylko kroki główne
     * @return nowy scenariusz z krokami do poziomu {@code maxDepth} włącznie
     * @throws NullPointerException     gdy {@code scenario} to {@code null}
     * @throws IllegalArgumentException gdy {@code maxDepth} jest mniejsze niż 1
     */
    public Scenario limitDepth(Scenario scenario, int maxDepth) {
        Objects.requireNonNull(scenario, "scenario");

        if (maxDepth < 1) {
            throw new IllegalArgumentException(
                    "Maximum depth must be at least 1"
            );
        }

        List<Step> limitedSteps = scenario.steps().stream()
                .map(step -> copyStep(step, 1, maxDepth))
                .toList();

        return new Scenario(
                scenario.title(),
                scenario.actors(),
                scenario.systemActor(),
                limitedSteps
        );
    }

    /**
     * Kopiuje krok razem z podscenariuszem do poziomu {@code maxDepth}.
     *
     * @param step         kopiowany krok
     * @param currentDepth poziom kopiowanego kroku, 1 dla kroków głównych
     * @param maxDepth     ostatni zachowywany poziom
     * @return kopia kroku; bez kroków podrzędnych, gdy osiągnięto {@code maxDepth}
     */
    private Step copyStep(Step step, int currentDepth, int maxDepth) {
        if (currentDepth >= maxDepth) {
            return new Step(step.text());
        }

        List<Step> copiedSubSteps = step.subSteps().stream()
                .map(subStep -> copyStep(
                        subStep,
                        currentDepth + 1,
                        maxDepth
                ))
                .toList();

        return new Step(step.text(), copiedSubSteps);
    }
}


package pl.sqc.service;
import org.springframework.stereotype.Service;
import pl.sqc.model.Scenario;
import pl.sqc.model.Step;
import java.util.List;
import java.util.Objects;

@Service
public class ScenarioDepthLimiter {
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


package pl.sqc.service;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.sqc.model.Scenario;
import pl.sqc.model.Step;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ScenarioDepthLimiterTest {

    private ScenarioDepthLimiter limiter;
    private Scenario scenario;

    @BeforeEach
    void setUp() {
        limiter = new ScenarioDepthLimiter();

        scenario = new Scenario(
                "Test scenario",
                List.of("User"),
                "System",
                List.of(
                        new Step("Step A"),
                        new Step("Step B", List.of(
                                new Step("Substep B1"),
                                new Step("Substep B2", List.of(
                                        new Step("Substep B2.1")
                                ))
                        ))
                )
        );
    }

    @Test
    void shouldReturnOnlyTopLevelStepsForDepthOne() {
        Scenario result = limiter.limitDepth(scenario, 1);

        assertEquals(2, result.steps().size());
        assertEquals("Step A", result.steps().get(0).text());
        assertEquals("Step B", result.steps().get(1).text());
        assertTrue(result.steps().get(0).subSteps().isEmpty());
        assertTrue(result.steps().get(1).subSteps().isEmpty());
    }

    @Test
    void shouldReturnFirstLevelSubstepsForDepthTwo() {
        Scenario result = limiter.limitDepth(scenario, 2);

        Step stepB = result.steps().get(1);

        assertEquals(2, stepB.subSteps().size());
        assertTrue(stepB.subSteps().get(0).subSteps().isEmpty());
        assertTrue(stepB.subSteps().get(1).subSteps().isEmpty());
    }

    @Test
    void shouldReturnSecondLevelSubstepsForDepthThree() {
        Scenario result = limiter.limitDepth(scenario, 3);

        Step stepB = result.steps().get(1);
        Step substepB2 = stepB.subSteps().get(1);

        assertEquals(1, substepB2.subSteps().size());
        assertEquals(
                "Substep B2.1",
                substepB2.subSteps().get(0).text()
        );
    }

    @Test
    void shouldReturnEntireTreeWhenDepthIsGreaterThanTreeDepth() {
        Scenario result = limiter.limitDepth(scenario, 10);

        Step substepB2 = result.steps().get(1)
                .subSteps().get(1);

        assertEquals(1, substepB2.subSteps().size());
    }

    @Test
    void shouldThrowExceptionWhenDepthIsZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> limiter.limitDepth(scenario, 0)
        );
    }

    @Test
    void shouldThrowExceptionWhenDepthIsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> limiter.limitDepth(scenario, -1)
        );
    }

    @Test
    void shouldNotModifyOriginalScenario() {
        limiter.limitDepth(scenario, 1);

        assertEquals(
                2,
                scenario.steps().get(1).subSteps().size()
        );

        assertEquals(
                1,
                scenario.steps().get(1)
                        .subSteps().get(1)
                        .subSteps().size()
        );
    }

    @Test
    void shouldCreateIndependentCopyOfScenario() {
        Scenario result = limiter.limitDepth(scenario, 3);

        assertNotSame(scenario, result);
        assertNotSame(scenario.steps(), result.steps());
        assertNotSame(scenario.steps().get(0), result.steps().get(0));
        assertNotSame(scenario.steps().get(1), result.steps().get(1));
        assertNotSame(scenario.steps().get(1).subSteps().get(0), result.steps().get(1).subSteps().get(0));
        assertEquals(scenario.title(), result.title());
        assertEquals(scenario.actors(), result.actors());
        assertEquals(scenario.systemActor(), result.systemActor());
    }
}


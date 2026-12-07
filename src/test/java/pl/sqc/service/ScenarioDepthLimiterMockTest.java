package pl.sqc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.sqc.model.Scenario;
import pl.sqc.model.Step;

@ExtendWith(MockitoExtension.class)
class ScenarioDepthLimiterMockTest {

    @Mock
    private Scenario scenario;

    @Mock
    private Step step;

    @InjectMocks
    private ScenarioDepthLimiter limiter;

    @Test
    void returnsNoStepsForScenarioWithoutSteps() {
        when(scenario.title()).thenReturn("Tytuł");
        when(scenario.systemActor()).thenReturn("System");
        when(scenario.actors()).thenReturn(List.of());
        when(scenario.steps()).thenReturn(List.of());

        assertEquals(List.of(), limiter.limitDepth(scenario, 1).steps());

        verify(scenario).steps();
    }

    @Test
    void doesNotReadSubStepsAtDepthLimit() {
        when(scenario.title()).thenReturn("Tytuł");
        when(scenario.systemActor()).thenReturn("System");
        when(scenario.actors()).thenReturn(List.of());
        when(scenario.steps()).thenReturn(List.of(step));
        when(step.text()).thenReturn("Krok");

        assertEquals(List.of(new Step("Krok")), limiter.limitDepth(scenario, 1).steps());

        verify(step).text();
        verify(step, never()).subSteps();
    }
}

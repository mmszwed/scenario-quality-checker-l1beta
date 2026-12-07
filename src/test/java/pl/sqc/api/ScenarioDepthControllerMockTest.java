package pl.sqc.api;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.sqc.model.Scenario;
import pl.sqc.service.ScenarioDepthLimiter;
import tools.jackson.databind.JsonNode;

@ExtendWith(MockitoExtension.class)
class ScenarioDepthControllerMockTest {

    @Mock
    private ScenarioDepthLimiter depthLimiter;

    @Mock
    private JsonNode body;

    @InjectMocks
    private ScenarioDepthController controller;

    private final Scenario scenario = new Scenario("Tytuł", List.of(), "System", List.of());

    @Test
    void returnsScenarioFromDepthLimiter() {
        Scenario limited = new Scenario("Przycięty", List.of(), "System", List.of());
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenReturn(scenario);
            when(depthLimiter.limitDepth(scenario, 2)).thenReturn(limited);

            assertSame(limited, controller.limitDepth(body, 2).getBody());

            verify(depthLimiter).limitDepth(scenario, 2);
        }
    }

    @Test
    void propagatesDepthLimiterFailure() {
        IllegalStateException failure = new IllegalStateException("głębokość");
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenReturn(scenario);
            when(depthLimiter.limitDepth(scenario, 1)).thenThrow(failure);

            assertSame(failure, assertThrows(IllegalStateException.class, () -> controller.limitDepth(body, 1)));

            verify(depthLimiter).limitDepth(scenario, 1);
        }
    }
}

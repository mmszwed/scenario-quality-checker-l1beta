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
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pl.sqc.analysis.AnalysisResult;
import pl.sqc.analysis.ScenarioAnalyzer;
import pl.sqc.model.Scenario;
import pl.sqc.model.Step;
import tools.jackson.databind.JsonNode;

@ExtendWith(MockitoExtension.class)
class ScenarioAnalysisControllerMockTest {

    @Mock
    private ScenarioAnalyzer analyzer;

    @Mock
    private JsonNode body;

    @InjectMocks
    private ScenarioAnalysisController controller;

    private final Scenario scenario = new Scenario("Tytuł", List.of("Bibliotekarz"), "System",
            List.of(new Step("System zapisuje dane", List.of())));

    @Test
    void returnsResultFromAnalyzer() {
        AnalysisResult expected = new AnalysisResult(1, 0, List.of());
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenReturn(scenario);
            when(analyzer.analyze(scenario)).thenReturn(expected);

            assertSame(expected, controller.analyze(body));

            verify(analyzer).analyze(scenario);
        }
    }

    @Test
    void propagatesAnalyzerFailure() {
        IllegalStateException failure = new IllegalStateException("analiza");
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenReturn(scenario);
            when(analyzer.analyze(scenario)).thenThrow(failure);

            assertSame(failure, assertThrows(IllegalStateException.class, () -> controller.analyze(body)));

            verify(analyzer).analyze(scenario);
        }
    }

    @Test
    void propagatesBadRequestFromMapper() {
        ResponseStatusException failure = new ResponseStatusException(HttpStatus.BAD_REQUEST, "błąd");
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenThrow(failure);

            assertSame(failure, assertThrows(ResponseStatusException.class, () -> controller.analyze(body)));

            mapper.verify(() -> ScenarioRequestMapper.toScenario(body));
        }
    }
}

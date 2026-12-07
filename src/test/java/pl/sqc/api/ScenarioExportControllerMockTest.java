package pl.sqc.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mockStatic;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.sqc.export.NumberedTextExporter;
import pl.sqc.model.Scenario;
import tools.jackson.databind.JsonNode;

@ExtendWith(MockitoExtension.class)
class ScenarioExportControllerMockTest {

    @Mock
    private JsonNode body;

    @InjectMocks
    private ScenarioExportController controller;

    private final Scenario scenario = new Scenario("Tytuł", List.of(), "System", List.of());

    @Test
    void returnsTextFromExporter() {
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class);
                MockedStatic<NumberedTextExporter> exporter = mockStatic(NumberedTextExporter.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenReturn(scenario);
            exporter.when(() -> NumberedTextExporter.export(scenario)).thenReturn("1. Krok\n");

            assertEquals(new ExportResponse("1. Krok\n"), controller.export(body));

            exporter.verify(() -> NumberedTextExporter.export(scenario));
        }
    }

    @Test
    void propagatesExporterFailure() {
        IllegalStateException failure = new IllegalStateException("eksport");
        try (MockedStatic<ScenarioRequestMapper> mapper = mockStatic(ScenarioRequestMapper.class);
                MockedStatic<NumberedTextExporter> exporter = mockStatic(NumberedTextExporter.class)) {
            mapper.when(() -> ScenarioRequestMapper.toScenario(body)).thenReturn(scenario);
            exporter.when(() -> NumberedTextExporter.export(scenario)).thenThrow(failure);

            assertSame(failure, assertThrows(IllegalStateException.class, () -> controller.export(body)));

            exporter.verify(() -> NumberedTextExporter.export(scenario));
        }
    }
}

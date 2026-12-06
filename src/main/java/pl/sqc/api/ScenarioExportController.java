package pl.sqc.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.sqc.export.NumberedTextExporter;
import pl.sqc.model.Scenario;
import tools.jackson.databind.JsonNode;

/**
 * Endpoint REST do eksportu scenariusza: {@code POST /api/scenarios/export}.
 *
 * <p>Przyjmuje scenariusz w tym samym formacie JSON co analiza i zwraca go w polu
 * {@code text} odpowiedzi JSON, jako tekst z numeracją kroków. Niepoprawne dane
 * kończą się odpowiedzią HTTP 400.
 */
@RestController
@RequestMapping("/api/scenarios")
public class ScenarioExportController {

    private static final Logger log = LoggerFactory.getLogger(ScenarioExportController.class);

    /**
     * Eksportuje scenariusz przesłany w treści żądania do tekstu z numeracją.
     *
     * @param body scenariusz w JSON: {@code title}, {@code actors}, {@code systemActor}
     *             i {@code steps} z zagnieżdżonymi {@code subSteps}
     * @return odpowiedź JSON z polem {@code text}: nagłówek scenariusza i kroki z numeracją,
     *         np. {@code 4.3. System zapisuje dane}
     * @throws org.springframework.web.server.ResponseStatusException z kodem 400,
     *         gdy JSON nie opisuje poprawnego scenariusza
     */
    @PostMapping(value = "/export", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ExportResponse export(@RequestBody JsonNode body) {
        Scenario scenario = ScenarioRequestMapper.toScenario(body);
        log.info("Eksport scenariusza '{}' do tekstu z numeracją", scenario.title());
        return new ExportResponse(NumberedTextExporter.export(scenario));
    }
}

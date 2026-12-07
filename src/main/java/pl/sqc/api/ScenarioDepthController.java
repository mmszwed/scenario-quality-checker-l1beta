package pl.sqc.api;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import pl.sqc.model.Scenario;
import pl.sqc.service.ScenarioDepthLimiter;
import tools.jackson.databind.JsonNode;

/**
 * Endpoint REST do ograniczania głębokości scenariusza:
 * {@code POST /api/scenarios/depth-limit?maxDepth=N}.
 *
 * <p>Przyjmuje scenariusz w tym samym formacie JSON co analiza i zwraca go
 * przyciętego do {@code N} poziomów. Niepoprawne dane kończą się odpowiedzią HTTP 400.
 */
@RestController
@RequestMapping("/api/scenarios")
public class ScenarioDepthController {

    /** Usługa przycinająca scenariusz do podanej głębokości. */
    private final ScenarioDepthLimiter depthLimiter;

    /**
     * Tworzy kontroler z usługą wstrzykiwaną przez Springa.
     *
     * @param depthLimiter usługa przycinająca scenariusz
     */
    public ScenarioDepthController(ScenarioDepthLimiter depthLimiter) {
        this.depthLimiter = depthLimiter;
    }

    /**
     * Przycina scenariusz przesłany w treści żądania.
     *
     * @param body     scenariusz w JSON: {@code title}, {@code actors}, {@code systemActor}
     *                 i {@code steps} z zagnieżdżonymi {@code subSteps}
     * @param maxDepth liczba zachowanych poziomów, co najmniej 1
     * @return odpowiedź HTTP 200 z przyciętym scenariuszem
     * @throws ResponseStatusException z kodem 400, gdy {@code maxDepth} jest mniejsze niż 1
     *                                 albo JSON nie opisuje poprawnego scenariusza
     */
    @PostMapping(
            value = "/depth-limit",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Scenario> limitDepth(
            @RequestBody JsonNode body,
            @RequestParam int maxDepth) {

        if (maxDepth < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pole maxDepth musi być liczbą całkowitą co najmniej 1");
        }

        Scenario scenario = ScenarioRequestMapper.toScenario(body);

        return ResponseEntity.ok(
                depthLimiter.limitDepth(scenario, maxDepth)
        );
    }
}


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

@RestController
@RequestMapping("/api/scenarios")
public class ScenarioDepthController {

    private final ScenarioDepthLimiter depthLimiter;

    public ScenarioDepthController(ScenarioDepthLimiter depthLimiter) {
        this.depthLimiter = depthLimiter;
    }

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


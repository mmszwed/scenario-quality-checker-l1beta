package pl.sqc.api;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.sqc.model.Scenario;
import pl.sqc.service.ScenarioDepthLimiter;

@RestController
@RequestMapping("/api/scenarios")
public class ScenarioDepthController {

    private final ScenarioDepthLimiter depthLimiter;

    public ScenarioDepthController(ScenarioDepthLimiter depthLimiter) {
        this.depthLimiter = depthLimiter;
    }

    @PostMapping("/depth-limit")
    public ResponseEntity<Scenario> limitDepth(
            @RequestBody Scenario scenario,
            @RequestParam int maxDepth) {

        if (maxDepth < 1) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                depthLimiter.limitDepth(scenario, maxDepth)
        );
    }
}


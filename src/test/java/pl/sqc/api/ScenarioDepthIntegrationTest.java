package pl.sqc.api;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ScenarioDepthIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String SCENARIO_JSON = """
            {
              "title": "Test",
              "actors": ["User"],
              "systemActor": "System",
              "steps": [
                {
                  "text": "Step A",
                  "subSteps": [
                    {
                      "text": "Substep A1",
                      "subSteps": [
                        {
                          "text": "Substep A1.1",
                          "subSteps": []
                        }
                      ]
                    }
                  ]
                }
              ]
            }
            """;

    @Test
    void shouldReturnScenarioForDepthOne() throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.steps[0].subSteps").isEmpty());
    }

    @Test
    void shouldReturnScenarioForDepthTwo() throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath(
                        "$.steps[0].subSteps[0].text"
                ).value("Substep A1"))
                .andExpect(jsonPath(
                        "$.steps[0].subSteps[0].subSteps"
                ).isEmpty());
    }

    @Test
    void shouldReturnScenarioForDepthThree() throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "3")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath(
                        "$.steps[0].subSteps[0].subSteps[0].text"
                ).value("Substep A1.1"))
                .andExpect(jsonPath(
                        "$.steps[0].subSteps[0].subSteps[0].subSteps"
                ).isEmpty());
    }

    @Test
    void shouldReturnBadRequestForZeroDepth() throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "0")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestForInvalidDepth() throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "abc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnEntireScenarioForDepthGreaterThanTree()
            throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "10")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath(
                        "$.steps[0].subSteps[0].subSteps[0].text"
                ).value("Substep A1.1"));
    }

    @Test
    void shouldReturnBadRequestForNegativeDepth() throws Exception {
        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "-1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SCENARIO_JSON))
                .andExpect(status().isBadRequest());
    }


    @Test
    void shouldReturnBadRequestForEmptyScenarioTitle() throws Exception {
        String invalidScenario = """
                {
                  "title": "",
                  "actors": ["User"],
                  "systemActor": "System",
                  "steps": []
                }
                """;

        mockMvc.perform(post("/api/scenarios/depth-limit")
                        .param("maxDepth", "2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidScenario))
                .andExpect(status().isBadRequest());
    }

}


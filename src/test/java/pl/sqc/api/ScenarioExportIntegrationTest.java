package pl.sqc.api;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import tools.jackson.databind.json.JsonMapper;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ScenarioExportIntegrationTest {

    @LocalServerPort
    private int port;

    @Test
    void exportsBookExampleAsNumberedText() throws IOException, InterruptedException {
        HttpResponse<String> response = post(Files.readString(Path.of("docs/examples/dodanie-ksiazki.json")));

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.headers().firstValue("Content-Type")).hasValue("application/json");
        assertThat(exportText(response.body())).isEqualTo("""
                Tytuł: Dodanie książki
                Aktorzy: Bibliotekarz
                Aktor systemowy: System

                1. Bibliotekarz wybiera opcje dodania nowej pozycji książkowej
                2. Wyświetla się formularz.
                3. Bibliotekarz podaje dane książki.
                4. IF: Bibliotekarz pragnie dodać egzemplarze książki
                  4.1. Bibliotekarz wybiera opcję definiowania egzemplarzy
                  4.2. System prezentuje zdefiniowane egzemplarze
                  4.3. FOR EACH egzemplarz:
                    4.3.1. Bibliotekarz wybiera opcję dodania egzemplarza
                    4.3.2. System prosi o podanie danych egzemplarza
                    4.3.3. Bibliotekarz podaje dane egzemplarza i zatwierdza.
                    4.3.4. System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.
                5. Bibliotekarz zatwierdza dodanie książki.
                6. System informuje o poprawnym dodaniu książki.
                """);
    }

    @Test
    void exportsEmptyScenario() throws IOException, InterruptedException {
        HttpResponse<String> response = post("""
                {"title":"Pusty scenariusz","systemActor":"System"}
                """);

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(exportText(response.body())).isEqualTo("""
                Tytuł: Pusty scenariusz
                Aktorzy:
                Aktor systemowy: System
                """);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{",
            "[]",
            """
            {"systemActor":"System"}
            """,
            """
            {"title":"Test","systemActor":"System","steps":[{"text":"Krok","subSteps":[{"text":" "}]}]}
            """
    })
    void returnsBadRequestForInvalidInput(String body) throws IOException, InterruptedException {
        assertThat(post(body).statusCode()).isEqualTo(400);
    }

    /** Odczytuje pole {@code text} z odpowiedzi JSON eksportu. */
    private static String exportText(String json) {
        return JsonMapper.builder().build().readTree(json).path("text").asString();
    }

    private HttpResponse<String> post(String body) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/api/scenarios/export"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
    }
}

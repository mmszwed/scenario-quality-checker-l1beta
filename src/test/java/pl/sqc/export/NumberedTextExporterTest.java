package pl.sqc.export;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import pl.sqc.model.Scenario;
import pl.sqc.model.Step;

class NumberedTextExporterTest {

    @Test
    void emptyScenarioExportsOnlyHeader() {
        Scenario scenario = new Scenario("Pusty", List.of(), "System", List.of());

        assertThat(NumberedTextExporter.export(scenario)).isEqualTo("""
                Tytuł: Pusty
                Aktorzy:
                Aktor systemowy: System
                """);
    }

    @Test
    void numbersStepsOnOneLevelFromOne() {
        Scenario scenario = new Scenario("Płaski", List.of("Bibliotekarz", "Czytelnik"), "System", List.of(
                new Step("Bibliotekarz loguje się"),
                new Step("System wyświetla panel"),
                new Step("Czytelnik wybiera książkę")));

        assertThat(NumberedTextExporter.export(scenario)).isEqualTo("""
                Tytuł: Płaski
                Aktorzy: Bibliotekarz, Czytelnik
                Aktor systemowy: System

                1. Bibliotekarz loguje się
                2. System wyświetla panel
                3. Czytelnik wybiera książkę
                """);
    }

    @Test
    void keepsParentPrefixOnFourLevels() {
        Scenario scenario = new Scenario("Zagnieżdżony", List.of("Bibliotekarz"), "System", List.of(
                new Step("Bibliotekarz wybiera opcję"),
                new Step("IF: Bibliotekarz chce dodać egzemplarz", List.of(
                        new Step("Bibliotekarz wybiera książkę"),
                        new Step("FOR EACH: egzemplarz", List.of(
                                new Step("System nadaje numer"),
                                new Step("IF: numer zajęty", List.of(
                                        new Step("System nadaje nowy numer"))))))),
                new Step("System zapisuje książkę")));

        assertThat(NumberedTextExporter.export(scenario)).isEqualTo("""
                Tytuł: Zagnieżdżony
                Aktorzy: Bibliotekarz
                Aktor systemowy: System

                1. Bibliotekarz wybiera opcję
                2. IF: Bibliotekarz chce dodać egzemplarz
                  2.1. Bibliotekarz wybiera książkę
                  2.2. FOR EACH: egzemplarz
                    2.2.1. System nadaje numer
                    2.2.2. IF: numer zajęty
                      2.2.2.1. System nadaje nowy numer
                3. System zapisuje książkę
                """);
    }

    @Test
    void restartsNumberingFromOneInEachSubScenario() {
        Scenario scenario = new Scenario("Dwa podscenariusze", List.of("Bibliotekarz"), "System", List.of(
                new Step("IF: Bibliotekarz dodaje książkę", List.of(
                        new Step("System wyświetla formularz"),
                        new Step("Bibliotekarz zatwierdza"))),
                new Step("ELSE: Bibliotekarz anuluje", List.of(
                        new Step("System wraca do listy")))));

        assertThat(NumberedTextExporter.export(scenario)).isEqualTo("""
                Tytuł: Dwa podscenariusze
                Aktorzy: Bibliotekarz
                Aktor systemowy: System

                1. IF: Bibliotekarz dodaje książkę
                  1.1. System wyświetla formularz
                  1.2. Bibliotekarz zatwierdza
                2. ELSE: Bibliotekarz anuluje
                  2.1. System wraca do listy
                """);
    }

    @Test
    void keepsStepTextUnchanged() {
        Scenario scenario = new Scenario("Tekst", List.of("Bibliotekarz"), "System", List.of(
                new Step("FOR EACH egzemplarz:  ze spacjami i znakami: ąęś 4.3.")));

        assertThat(NumberedTextExporter.export(scenario))
                .endsWith("1. FOR EACH egzemplarz:  ze spacjami i znakami: ąęś 4.3.\n");
    }
}

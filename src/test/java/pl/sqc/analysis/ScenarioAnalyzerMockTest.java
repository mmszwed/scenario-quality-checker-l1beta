package pl.sqc.analysis;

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
import pl.sqc.model.Scenario;

@ExtendWith(MockitoExtension.class)
class ScenarioAnalyzerMockTest {

    @Mock
    private Scenario scenario;

    @InjectMocks
    private ScenarioAnalyzer analyzer;

    @Test
    void takesStepCountFromStepCounter() {
        try (MockedStatic<StepCounter> steps = mockStatic(StepCounter.class);
                MockedStatic<KeywordStepCounter> keywords = mockStatic(KeywordStepCounter.class);
                MockedStatic<MissingActorVisitor> actors = mockStatic(MissingActorVisitor.class)) {
            steps.when(() -> StepCounter.countSteps(scenario)).thenReturn(7);

            assertEquals(7, analyzer.analyze(scenario).stepCount());

            steps.verify(() -> StepCounter.countSteps(scenario));
        }
    }

    @Test
    void takesKeywordCountFromKeywordStepCounter() {
        try (MockedStatic<StepCounter> steps = mockStatic(StepCounter.class);
                MockedStatic<KeywordStepCounter> keywords = mockStatic(KeywordStepCounter.class);
                MockedStatic<MissingActorVisitor> actors = mockStatic(MissingActorVisitor.class)) {
            keywords.when(() -> KeywordStepCounter.countKeywordSteps(scenario)).thenReturn(3);

            assertEquals(3, analyzer.analyze(scenario).keywordStepCount());

            keywords.verify(() -> KeywordStepCounter.countKeywordSteps(scenario));
        }
    }

    @Test
    void returnsEmptyMissingActorListFromVisitor() {
        try (MockedStatic<StepCounter> steps = mockStatic(StepCounter.class);
                MockedStatic<KeywordStepCounter> keywords = mockStatic(KeywordStepCounter.class);
                MockedStatic<MissingActorVisitor> actors = mockStatic(MissingActorVisitor.class)) {
            actors.when(() -> MissingActorVisitor.findMissingActorSteps(scenario)).thenReturn(List.of());

            assertEquals(List.of(), analyzer.analyze(scenario).missingActorSteps());

            actors.verify(() -> MissingActorVisitor.findMissingActorSteps(scenario));
        }
    }

    @Test
    void propagatesStepCounterFailure() {
        IllegalStateException failure = new IllegalStateException("liczenie kroków");
        try (MockedStatic<StepCounter> steps = mockStatic(StepCounter.class)) {
            steps.when(() -> StepCounter.countSteps(scenario)).thenThrow(failure);

            assertSame(failure, assertThrows(IllegalStateException.class, () -> analyzer.analyze(scenario)));

            steps.verify(() -> StepCounter.countSteps(scenario));
        }
    }

    @Test
    void propagatesMissingActorVisitorFailure() {
        IllegalStateException failure = new IllegalStateException("aktorzy");
        try (MockedStatic<StepCounter> steps = mockStatic(StepCounter.class);
                MockedStatic<KeywordStepCounter> keywords = mockStatic(KeywordStepCounter.class);
                MockedStatic<MissingActorVisitor> actors = mockStatic(MissingActorVisitor.class)) {
            actors.when(() -> MissingActorVisitor.findMissingActorSteps(scenario)).thenThrow(failure);

            assertSame(failure, assertThrows(IllegalStateException.class, () -> analyzer.analyze(scenario)));

            actors.verify(() -> MissingActorVisitor.findMissingActorSteps(scenario));
        }
    }
}

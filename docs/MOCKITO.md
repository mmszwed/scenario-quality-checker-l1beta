# Testy z mockami

JUnit 5 i Mockito, bez `@SpringBootTest`. Metody statyczne są mockowane przez `mockStatic`.

| Metoda testowa | Wywołanie sprawdzone przez verify | Scenariusz |
|---|---|---|
| `ScenarioAnalysisControllerMockTest.returnsResultFromAnalyzer` | `ScenarioAnalyzer.analyze(scenario)` | Kontroler zwraca wynik usługi |
| `ScenarioAnalysisControllerMockTest.propagatesAnalyzerFailure` | `ScenarioAnalyzer.analyze(scenario)` | Wyjątek usługi wychodzi z kontrolera |
| `ScenarioAnalysisControllerMockTest.propagatesBadRequestFromMapper` | `ScenarioRequestMapper.toScenario(body)` | Błędny JSON daje wyjątek 400 |
| `ScenarioExportControllerMockTest.returnsTextFromExporter` | `NumberedTextExporter.export(scenario)` | Tekst eksportu trafia do odpowiedzi |
| `ScenarioExportControllerMockTest.propagatesExporterFailure` | `NumberedTextExporter.export(scenario)` | Wyjątek eksportu wychodzi z kontrolera |
| `ScenarioAnalyzerMockTest.takesStepCountFromStepCounter` | `StepCounter.countSteps(scenario)` | Liczba kroków trafia do wyniku |
| `ScenarioAnalyzerMockTest.takesKeywordCountFromKeywordStepCounter` | `KeywordStepCounter.countKeywordSteps(scenario)` | Liczba słów kluczowych trafia do wyniku |
| `ScenarioAnalyzerMockTest.returnsEmptyMissingActorListFromVisitor` | `MissingActorVisitor.findMissingActorSteps(scenario)` | Pusta lista kroków bez aktora |
| `ScenarioAnalyzerMockTest.propagatesStepCounterFailure` | `StepCounter.countSteps(scenario)` | Wyjątek licznika przerywa analizę |
| `ScenarioAnalyzerMockTest.propagatesMissingActorVisitorFailure` | `MissingActorVisitor.findMissingActorSteps(scenario)` | Wyjątek wyszukiwania aktorów przerywa analizę |
| `ScenarioDepthControllerMockTest.returnsScenarioFromDepthLimiter` | `ScenarioDepthLimiter.limitDepth(scenario, 2)` | Kontroler zwraca przycięty scenariusz |
| `ScenarioDepthControllerMockTest.propagatesDepthLimiterFailure` | `ScenarioDepthLimiter.limitDepth(scenario, 1)` | Wyjątek usługi wychodzi z kontrolera |
| `ScenarioDepthLimiterMockTest.returnsNoStepsForScenarioWithoutSteps` | `Scenario.steps()` | Scenariusz bez kroków daje pustą listę |
| `ScenarioDepthLimiterMockTest.doesNotReadSubStepsAtDepthLimit` | `Step.text()`, `Step.subSteps()` z `never()` | Na limicie głębokości podkroki nie są czytane |

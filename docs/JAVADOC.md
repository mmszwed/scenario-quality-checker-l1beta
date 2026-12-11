# Javadoc

## Udokumentowane typy

1. `pl.sqc.model.Scenario`
2. `pl.sqc.model.Step`
3. `pl.sqc.model.ScenarioVisitor`
4. `pl.sqc.analysis.StepCounter`
5. `pl.sqc.analysis.MissingActorVisitor`
6. `pl.sqc.service.ScenarioDepthLimiter`
7. `pl.sqc.api.ScenarioDepthController`

## Generowanie

```
mvn package
```

Strona główna dokumentacji: `target/reports/apidocs/index.html`.

## CI

[Wydanie 0.2.0](https://github.com/mmszwed/scenario-quality-checker-l1beta/releases/tag/0.2.0) udostępnia paczkę `javadoc-0.2.0.zip` z dokumentacją wygenerowaną przez CI dla wydawanego commita. Po rozpakowaniu otwórz `index.html`.

[Artefakt javadoc](https://github.com/mmszwed/scenario-quality-checker-l1beta/actions/runs/47885987060/artifacts/16090356179). GitHub przechowuje go 7 dni, później należy pobrać artefakt z nowszego przebiegu Java CI.

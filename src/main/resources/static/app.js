(() => {
  "use strict";

  const EXAMPLE = {
    title: "Dodanie książki",
    actors: ["Bibliotekarz"],
    systemActor: "System",
    steps: [
      { text: "Bibliotekarz wybiera opcje dodania nowej pozycji książkowej" },
      { text: "Wyświetla się formularz." },
      { text: "Bibliotekarz podaje dane książki." },
      {
        text: "IF: Bibliotekarz pragnie dodać egzemplarze książki",
        subSteps: [
          { text: "Bibliotekarz wybiera opcję definiowania egzemplarzy" },
          { text: "System prezentuje zdefiniowane egzemplarze" },
          {
            text: "FOR EACH egzemplarz:",
            subSteps: [
              { text: "Bibliotekarz wybiera opcję dodania egzemplarza" },
              { text: "System prosi o podanie danych egzemplarza" },
              { text: "Bibliotekarz podaje dane egzemplarza i zatwierdza." },
              {
                text: "System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.",
              },
            ],
          },
        ],
      },
      { text: "Bibliotekarz zatwierdza dodanie książki." },
      { text: "System informuje o poprawnym dodaniu książki." },
    ],
  };

  const $ = (id) => document.getElementById(id);

  const input = $("scenario-input");
  const statusEl = $("status");
  const errorEl = $("error");
  const buttons = document.querySelectorAll("button:not([data-copy])");

  /** Błąd, którego treść można pokazać użytkownikowi. */
  class UserError extends Error {}

  function showError(message) {
    errorEl.textContent = message;
  }

  function clearError() {
    errorEl.textContent = "";
  }

  function setBusy(busy, message = "") {
    statusEl.textContent = message;
    buttons.forEach((button) => {
      button.disabled = busy;
    });
  }

  /** Odczytuje scenariusz z edytora; przy błędzie JSON zgłasza czytelny komunikat. */
  function readScenario() {
    try {
      return JSON.parse(input.value);
    } catch (error) {
      throw new UserError("Niepoprawny JSON: " + error.message);
    }
  }

  /** Wysyła żądanie do API na tym samym adresie co strona. Zwraca tekst odpowiedzi. */
  async function callApi(path, body, expectJson) {
    let response;
    try {
      response = await fetch(path, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body),
      });
    } catch (error) {
      throw new UserError(
        "Brak połączenia z serwerem. Sprawdź, czy aplikacja działa.",
      );
    }

    if (!response.ok) {
      if (response.status === 400) {
        throw new UserError(
          "Serwer odrzucił dane (HTTP 400). Sprawdź pola title, systemActor i text.",
        );
      }
      throw new UserError(
        "Serwer zwrócił błąd (HTTP " + response.status + ").",
      );
    }

    const text = await response.text();
    return expectJson ? JSON.parse(text) : text;
  }

  /** Uruchamia operację, pokazuje stan przetwarzania i błędy. Treść edytora zostaje bez zmian. */
  async function run(message, operation) {
    clearError();
    setBusy(true, message);
    try {
      await operation();
      statusEl.textContent = "Gotowe.";
    } catch (error) {
      statusEl.textContent = "";
      showError(
        error instanceof UserError
          ? error.message
          : "Wystąpił nieoczekiwany błąd.",
      );
    } finally {
      setBusy(false, statusEl.textContent);
    }
  }

  function renderAnalysis(result) {
    $("step-count").textContent = String(result.stepCount);
    $("keyword-count").textContent = String(result.keywordStepCount);

    const list = $("missing-list");
    list.replaceChildren();
    result.missingActorSteps.forEach((step) => {
      const item = document.createElement("li");
      const path = document.createElement("span");
      path.className = "path";
      path.textContent = step.path;
      item.append(path, document.createTextNode(step.text));
      list.append(item);
    });
    $("missing-empty").textContent =
      result.missingActorSteps.length > 0
        ? ""
        : "Wszystkie kroki zaczynają się od aktora.";
  }

  function showOutput(id, text) {
    const output = $(id);
    output.textContent = text;
  }

  function copyText(text, button) {
    const original = button.textContent;
    navigator.clipboard.writeText(text).then(
      () => {
        button.textContent = "Skopiowano";
        setTimeout(() => {
          button.textContent = original;
        }, 1500);
      },
      () => {
        showError("Nie udało się skopiować. Zaznacz tekst ręcznie.");
      },
    );
  }

  $("load-example").addEventListener("click", () => {
    input.value = JSON.stringify(EXAMPLE, null, 2);
    clearError();
    statusEl.textContent = "Wczytano przykład.";
  });

  $("analyze").addEventListener("click", () =>
    run("Analizuję…", async () => {
      const scenario = readScenario();
      renderAnalysis(await callApi("/api/scenarios/analyze", scenario, true));
    }),
  );

  $("export").addEventListener("click", () =>
    run("Eksportuję…", async () => {
      const scenario = readScenario();
      const result = await callApi("/api/scenarios/export", scenario, true);
      showOutput("export-output", result.text);
      $("copy-export").disabled = false;
    }),
  );

  $("copy-export").addEventListener("click", (event) =>
    copyText($("export-output").textContent, event.currentTarget),
  );

  $("limit-depth").addEventListener("click", () =>
    run("Ograniczam głębokość…", async () => {
      const depth = Number($("max-depth").value);
      if (!Number.isInteger(depth) || depth < 1) {
        throw new UserError(
          "Maksymalna głębokość musi być liczbą całkowitą co najmniej 1.",
        );
      }
      const scenario = readScenario();
      const limited = await callApi(
        "/api/scenarios/depth-limit?maxDepth=" + depth,
        scenario,
        true,
      );
      showOutput("depth-output", JSON.stringify(limited, null, 2));
      $("copy-depth").disabled = false;
    }),
  );

  $("copy-depth").addEventListener("click", (event) =>
    copyText($("depth-output").textContent, event.currentTarget),
  );
})();

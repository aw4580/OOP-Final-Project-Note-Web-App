//const form = document.getElementById('coordinate-form');

// To test, run the server and in terminal, try:
// curl -i -X POST http://localhost:8080/move -d "notetype=standard&x=10&y=20&text=hello"
// curl -i -X POST http://localhost:8080/move -d "notetype=golden&x=abc&y=20&text=hello"
// replace localhost with whichever port Javalin is running on

const form = document.getElementById("note-form");

const xInput = document.getElementById("x");
const yInput = document.getElementById("y");
const textInput = document.getElementById("text");
const notesContainer = document.getElementById("notes-container");
const submitButton = form.querySelector('button[type="submit"]');
const submittedCoordinate = document.getElementById("submitted-coordinate");

// TODO:
// Discuss whether or not note rendering should be handled by MainUI
const SCALE = 1;

// TODO: NOTE THAT renderNote should belong to the NOTEHANDLER class, to be migrated.
// NOTES SHOULD ALSO BE CREATED FIRST VIA INVOKING THE NOTEFACTORY class
function renderNote(noteType, x, y, text) {
  if (!notesContainer) return;

  const square = document.createElement("div");
  square.className = `note note-${noteType || "standard"}`;
  square.style.left = `${x * SCALE}px`;
  square.style.top = `${y * SCALE}px`;

  const meta = document.createElement("small");
  meta.textContent = `[${noteType || "none"}] (${x}, ${y})`;

  const body = document.createElement("p");
  body.textContent = text;

  square.append(meta, body);
  notesContainer.append(square);
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const x = xInput.valueAsNumber;
  const y = yInput.valueAsNumber;
  const text = textInput.value;
  const noteRadio = form.querySelector('input[name="notetype"]:checked');
  const noteType = noteRadio ? noteRadio.value : null;

  submitButton.disabled = true;
  try {
    const response = await fetch("/move", {
      method: "POST",
      body: new URLSearchParams({ notetype: noteType ?? "", x, y, text }),
    });
    if (response.ok) {
      submittedCoordinate.value = `Moved to (${x}, ${y}).`;
      renderNote(noteType, x, y, text);
    } else if (response.status === 400) {
      submittedCoordinate.value = "Enter two integer coordinates.";
    } else {
      submittedCoordinate.value = "Could not move to those coordinates.";
    }
  } catch {
    submittedCoordinate.value = "Could not connect to the coordinate server.";
  } finally {
    submitButton.disabled = false;
  }
});

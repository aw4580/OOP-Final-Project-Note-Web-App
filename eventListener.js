//const form = document.getElementById('coordinate-form');

const form = document.getElementById("note-form");

const xInput = document.getElementById("x");
const yInput = document.getElementById("y");
const textInput = document.getElementById("text");
const notesContainer = document.getElementById("notes-container");
const submitButton = form.querySelector('button[type="submit"]');
const submittedCoordinate = document.getElementById("submitted-coordinate");
const noteRenderer = new NoteRenderer(notesContainer);

async function loadNotes() {
  try {
    const response = await fetch("/notes");
    if (response.ok) noteRenderer.renderAll(await response.json());
  } catch {
    submittedCoordinate.value = "Could not load saved notes.";
  }
}

loadNotes();

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const x = xInput.valueAsNumber;
  const y = yInput.valueAsNumber;
  const text = textInput.value;
  const noteRadio = form.querySelector('input[name="notetype"]:checked');
  const noteType = noteRadio ? noteRadio.value : null;

  submitButton.disabled = true;
  try {
    const response = await fetch("/notes", {
      method: "POST",
      body: new URLSearchParams({ notetype: noteType ?? "", x, y, text }),
    });
    if (response.ok) {
      submittedCoordinate.value = `Saved note at (${x}, ${y}).`;
      noteRenderer.render(await response.json());
    } else if (response.status === 400) {
      submittedCoordinate.value = "Enter two integer coordinates.";
    } else {
      const details = await response.text();
      submittedCoordinate.value = details
        ? `Could not save the note: ${details}`
        : "Could not save the note.";
    }
  } catch {
    submittedCoordinate.value = "Could not connect to the coordinate server.";
  } finally {
    submitButton.disabled = false;
  }
});

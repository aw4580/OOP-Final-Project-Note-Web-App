const form = document.getElementById("note-form");

const noteOptions = form.querySelectorAll("[data-note-types]");
const notesContainer = document.getElementById("notes-container");
const submitButton = form.querySelector('button[type="submit"]');
const submittedCoordinate = document.getElementById("submitted-coordinate");
const noteRenderer = new NoteRenderer(notesContainer);

function updateNoteOptions() {
  const type = form.elements.notetype.value;
  for (const options of noteOptions) {
    const applies = options.dataset.noteTypes.split(" ").includes(type);
    options.hidden = !applies;
    options.disabled = !applies;
  }
}

form.addEventListener("change", (event) => {
  if (event.target.name === "notetype") updateNoteOptions();
});
window.addEventListener("pageshow", updateNoteOptions);
updateNoteOptions();

async function loadNotes() {
  try {
    const response = await fetch("/notes");
    if (response.ok) noteRenderer.renderAll(await response.json());
  } catch {
    submittedCoordinate.value = "Could not load saved notes.";
  }
}

const initialNotes = loadNotes();

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const fields = new URLSearchParams(new FormData(form));
  const localExpiration = fields.get("expireTime");
  if (localExpiration !== null) {
    const expiration = new Date(localExpiration);
    if (!Number.isFinite(expiration.getTime()) || expiration.getTime() <= Date.now()) {
      submittedCoordinate.value = "Choose an expiration time in the future.";
      return;
    }
    fields.set("expireTime", expiration.toISOString());
  }

  submitButton.disabled = true;
  let saved = false;
  try {
    await initialNotes;
    const response = await fetch("/notes", {
      method: "POST",
      body: fields,
    });
    if (response.ok) {
      saved = true;
      const note = await response.json();
      const { xPosition, yPosition } = note.position;
      submittedCoordinate.value = `Saved note at (${xPosition}, ${yPosition}).`;
      noteRenderer.render(note);
    } else {
      const details = await response.text();
      submittedCoordinate.value = details
        ? `Could not save the note: ${details}`
        : "Could not save the note.";
    }
  } catch (error) {
    console.error(error);
    submittedCoordinate.value = saved
      ? "Note saved, but it could not be displayed. Reload the page to see it."
      : "Could not connect to the note server.";
  } finally {
    submitButton.disabled = false;
  }
});

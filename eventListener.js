//const form = document.getElementById('coordinate-form');

// To test, run the server and in terminal, try:
// curl -i -X POST http://localhost:8080/move -d "notetype=standard&x=10&y=20&text=hello"
// curl -i -X POST http://localhost:8080/move -d "notetype=golden&x=abc&y=20&text=hello"
// replace localhost with whichever port Javalin is running on
// replace localhost with whichever port Javalin is running on

const form = document.getElementById('note-form');

const xInput = document.getElementById('x');
const yInput = document.getElementById('y');
const textInput = document.getElementById('text');
const submitButton = form.querySelector('button[type="submit"]');
const submittedCoordinate = document.getElementById('submitted-coordinate');

form.addEventListener('submit', async (event) => {
  event.preventDefault();
  const x = xInput.valueAsNumber;
  const y = yInput.valueAsNumber;
  const text = textInput.value;
  const noteRadio = form.querySelector('input[name="notetype"]:checked');
  const noteType = noteRadio ? noteRadio.value : null;

  submitButton.disabled = true;
  try {
    const response = await fetch('/move', {
      method: 'POST',
      body: new URLSearchParams({ notetype: noteType ?? '', x, y, text })
    });
    if (response.ok) {
      submittedCoordinate.value = `Moved to (${x}, ${y}).`;
    } else if (response.status === 400) {
      submittedCoordinate.value = 'Enter two integer coordinates.';
    } else {
      submittedCoordinate.value = 'Could not move to those coordinates.';
    }
  } catch {
    submittedCoordinate.value = 'Could not connect to the coordinate server.';
  } finally {
    submitButton.disabled = false;
  }
});

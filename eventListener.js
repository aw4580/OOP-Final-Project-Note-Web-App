//const form = document.getElementById('coordinate-form');

// To test, run the server and in terminal, try:
// curl -i -X POST http://localhost:8080/move -d "x=10&y=20"
// curl -i -X POST http://localhost:8080/move -d "x=abc&y=20"
// replace localhost with whichever port Javalin is running on

const form = document.getElementById('note-form');

const xInput = document.getElementById('x');
const yInput = document.getElementById('y');
const submitButton = form.querySelector('button[type="submit"]');
const submittedCoordinate = document.getElementById('submitted-coordinate');

form.addEventListener('submit', async (event) => {
  event.preventDefault();
  const x = xInput.valueAsNumber;
  const y = yInput.valueAsNumber;
  const noteRadio = form.querySelector('input[name="notetype"]:checked');
  const noteType = noteRadio ? noteRadio.value : null;

  submitButton.disabled = true;
  try {
    const response = await fetch('/move', {
      method: 'POST',
      body: new URLSearchParams({ x, y })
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

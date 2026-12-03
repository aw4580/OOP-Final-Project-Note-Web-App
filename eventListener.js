//const form = document.getElementById('coordinate-form');
const form = document.getElementById('note-form');
const xInput = document.getElementById('x');
const yInput = document.getElementById('y');
const submitButton = form.querySelector('button[type="submit"]');
const submittedCoordinate = document.getElementById('submitted-coordinate');

form.addEventListener('submit', async (event) => {
  event.preventDefault();
  const x = xInput.valueAsNumber;
  const y = yInput.valueAsNumber;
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

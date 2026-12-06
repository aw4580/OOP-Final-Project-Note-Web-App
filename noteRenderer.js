class NoteRenderer {
  constructor(container) {
    this.container = container;
  }

  render(noteData) {
    if (!this.container || !noteData) return;

    const x = noteData.position?.xPosition ?? 0;
    const y = noteData.position?.yPosition ?? 0;
    const type = noteData.type || "standard";
    const element = document.createElement("div");
    element.className = `note note-${type}`;
    element.style.left = `${x}px`;
    element.style.top = `${y}px`;

    const meta = document.createElement("small");
    meta.textContent = `[${type}] (${x}, ${y})`;
    const body = document.createElement("p");
    body.textContent = noteData.textContent || "";
    element.append(meta, body);
    this.container.append(element);
  }

  renderAll(notes) {
    this.container.replaceChildren();
    notes.forEach((note) => this.render(note));
  }
}

class NoteRenderer {
  constructor(container) {
    this.container = container;
    this.expiration = createNoteExpiration();
  }

  render(noteData) {
    if (!this.container || !noteData) return;

    const expiration = Date.parse(noteData.expireTime);
    if (expiration <= Date.now()) return;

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

    applyColor(element, noteData.color);
    addHoverMessage(element, noteData.hoverMessage);
    this.container.append(element);
    this.expiration.schedule(element, expiration);
  }

  renderAll(notes) {
    this.expiration.clear();
    this.container.replaceChildren();
    notes.forEach((note) => this.render(note));
  }
}

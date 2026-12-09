function createNoteExpiration() {
  const timers = new Set();

  function schedule(element, expiration) {
    if (!Number.isFinite(expiration)) return;

    const remaining = expiration - Date.now();
    if (remaining <= 0) {
      element.remove();
      return;
    }

    // Browsers cap a timeout at a signed 32-bit integer.
    const timer = setTimeout(() => {
      timers.delete(timer);
      schedule(element, expiration);
    }, Math.min(remaining, 2_147_483_647));
    timers.add(timer);
  }

  function clear() {
    timers.forEach((timer) => clearTimeout(timer));
    timers.clear();
  }

  return { schedule, clear };
}

function addHoverMessage(element, hoverMessage) {
  if (!hoverMessage) return;

  const message = document.createElement("p");
  message.className = "note-hover-message";
  message.textContent = hoverMessage;
  element.tabIndex = 0;
  element.lastElementChild.before(message);
}

function applyColor(element, color) {
  if (typeof color !== "string" || !/^#[0-9a-f]{6}$/i.test(color)) return;

  element.style.backgroundColor = color;
  const [red, green, blue] = color.slice(1).match(/../g).map((hex) => {
    const channel = parseInt(hex, 16) / 255;
    return channel <= 0.04045 ? channel / 12.92 : ((channel + 0.055) / 1.055) ** 2.4;
  });
  const luminance = 0.2126 * red + 0.7152 * green + 0.0722 * blue;
  element.style.color = luminance < 0.179 ? "#fff" : "#000";
}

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

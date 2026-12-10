# Karate Kata Step Cards

A minimal Java Swing desktop application for stepping through Karate Kata movements one card at a time.

---

## Features

| Feature | Details |
|---|---|
| **Card Display** | Shows the current Kata movement name (e.g., `Step 2: Low Block`) in a large, centred label |
| **Navigation** | `◀ Previous` and `Next ▶` buttons to move between steps |
| **Status** | Live `Step X of Y` counter below the card |
| **Done / Reset** | Resets to Step 1 and shows a completion dialog |

---

## Kata Steps (hardcoded)

1. Ready Stance (Yoi)
2. Low Block (Gedan Barai)
3. Reverse Punch (Gyaku-zuki)
4. Rising Block (Age-uke)
5. Front Kick (Mae-geri)
6. Knife-hand Block (Shuto-uke)
7. Side Punch (Yoko-zuki)
8. Return to Ready (Naore)

---

## Requirements

- Java 8 or later (JDK)

---

## Build & Run

```bash
# Compile
javac KataStepCards.java

# Run
java KataStepCards
```

---

## File Structure

```
Karate Kata Step Cards/
├── KataStepCards.java   ← single-file app (all logic + UI)
└── README.md            ← this file
```

---

## How It Works

- All steps are stored in a hardcoded `String[]` array.
- A single `current` index tracks the active step.
- Button listeners increment/decrement the index and call `refresh()` to update the UI.
- The `Previous` button is disabled on the first step; `Next` is disabled on the last.
- `Done / Reset` sets `current = 0` and shows a `JOptionPane` dialog.

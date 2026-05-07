# 🌱 Pianta la Pianta

A turn-based card game built with Java and JavaFX, developed as a university project at the University of Bologna.

The game is entirely original — rules, card types, and mechanics were designed from scratch by a team of three computer science students.

---

## 🎮 Gameplay

Players take turns drawing and playing cards to grow their plant, using resources like water, light, seeds, and fertilizer while managing special event cards that can shake up the game.

**Cards in the deck:**
- `ACQUA` (Water) — 14 copies
- `LUCE` (Light) — 10 copies
- `FERTILIZZANTE` (Fertilizer) — 6 copies
- `SEME` (Seed) — 6 copies
- `PALA` (Shovel) — 6 copies
- `CASSA` (Crate) — 5 copies
- `CESOIE` (Shears) — 5 copies

**Special event cards (Imprevisti):**
- `JOLLY` — 7 copies
- `CAMBIACARTE` (Swap cards) — 6 copies
- `MEGABOOST` — 5 copies

When the deck runs out, discarded cards are reshuffled automatically.

---

## 👥 Players & Game Modes

- **Standard match:** 3 players per game, played on the same machine
- **Bot support:** if fewer than 3 human players are available, AI bots fill the remaining spots
- **Tournament mode:** up to 9 players can register and compete in a bracket of 3-player matches

---

## ✨ Features

- 🎴 Full graphical interface built with JavaFX
- 🤖 Bot opponents with automated play logic
- 🏆 Persistent leaderboard tracking wins across sessions
- 💾 Save and load games in progress
- 🏅 Tournament bracket management
- 👤 Player profile management (add, edit, delete)
- 🔐 Admin login for leaderboard, creating game, and player management

---

## 🛠️ Tech Stack

| Tool | Details |
|------|---------|
| Language | Java 16 |
| UI Framework | JavaFX 16 |
| Build Tool | Maven |
| Additional Libraries | ControlsFX, BootstrapFX |
| IDE | IntelliJ IDEA |

---

## 🚀 How to Run

### Option 1 — Run the JAR directly (Windows)

Double-click `run_SPACCA.bat`, or run from terminal:

```bash
java -jar out/artifacts/PiantaLaPianta3_jar/PiantaLaPianta3.jar
```

### Option 2 — Build from source with Maven

```bash
mvn clean package
java -jar target/piantalapianta3-1.0-SNAPSHOT.jar
```

> **Requirements:** Java 16 or higher must be installed.

---

## 📁 Project Structure

```
src/
└── main/
    ├── java/com/example/piantalapianta3/
    │   ├── Main.java                        # App entry point
    │   ├── Carta.java                       # Card model
    │   ├── Mazzo.java                       # Deck logic
    │   ├── Giocatore.java                   # Player model
    │   ├── BOT.java                         # Bot logic
    │   ├── LeaderBoard.java                 # Leaderboard persistence
    │   ├── CampoGiocoController.java        # Main game screen controller
    │   ├── SchermataTorneoController.java   # Tournament screen controller
    │   └── ...                              # Other controllers and models
    └── resources/
        ├── *.fxml                           # JavaFX UI layouts
        ├── *.png / *.jpg                    # Card and background images
        └── *.css                            # Stylesheets
```

---

## 👨‍💻 Authors

Developed in 2024 as a Java course project at the **University of Bologna**.

---

## 📌 Notes

The game interface is in Italian. This project was built for educational purposes and is not intended for commercial use.

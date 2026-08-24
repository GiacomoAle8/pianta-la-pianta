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
- 🔐 Admin login for leaderboard and player management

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

> ⚠️ **This application requires JavaFX 16 to run.** A standard Java installation is not enough — follow the steps below.

### Step 1 — Install Java 16 and JavaFX 16

1. Download and install **Java 16** from [adoptium.net](https://adoptium.net)
2. Download **JavaFX 16 SDK** from [gluonhq.com/products/javafx](https://gluonhq.com/products/javafx) (choose SDK, Windows, version 16)
3. Extract the JavaFX SDK somewhere on your PC, e.g. `C:\javafx-sdk-16`

### Option 1 — Run the JAR (Windows)

From terminal, replacing the path with where you extracted JavaFX:

```bash
java --module-path "C:\javafx-sdk-16\lib" --add-modules javafx.controls,javafx.fxml -jar PiantaLaPianta3.jar
```

### Option 2 — Build from source with Maven

If you have Maven installed, JavaFX is handled automatically via `pom.xml`:

```bash
mvn clean package
mvn javafx:run
```

> **Requirements:** Java 16, JavaFX 16, Maven 3.6+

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

Developed in 2024 by **Giacomo Aleotti, Alice Bonora, Thomas Gualandi, Lorenzo Grasso** as a Java course project at the **University of Bologna**.

---

## 📌 Notes

The game interface is in Italian. This project was built for educational purposes and is not intended for commercial use.

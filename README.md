<div align="center">

# 🍬 Mini Candy Crash

**A colorful Match-3 puzzle game built with Java and Java Swing**

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue)
![Status](https://img.shields.io/badge/Status-Playable-brightgreen)
![License](https://img.shields.io/badge/License-MIT-yellow)

</div>

---

## 📖 About

Mini Candy Crash is a classic Match-3 game inspired by Candy Crush. Swap two neighbouring blocks to line up **three or more of the same color**, watch them pop, and score points as new blocks fall into place. Chain reactions can clear even more blocks for free.

It started as a beginner-friendly project to practise **Object-Oriented Programming**, **GUI development**, **event handling** and **game logic**, and it is organised into small, focused packages and classes.

---

## ✨ Features

- 🎨 Colorful **10×10** board with 6 clearly different colors (size is configurable)
- 👆 Click to select, click again to deselect
- 🔄 Swap adjacent blocks
- ↩️ Invalid moves (no match) slide back automatically
- 🔍 Match detection for 3 or more blocks, in rows and columns
- 💥 Matched blocks are cleared
- ⬇️ Gravity: blocks above a gap fall down
- 🌧️ New random blocks drop in from the top
- 🔗 Chain reactions: new matches are cleared automatically
- 🏆 Score system (10 points per cleared block)
- 🔁 Restart button
- 🎬 Smooth animations for swap, clear, fall and refill
- 🧩 Every new board starts with no ready-made matches

---

## 🕹️ How to Play

1. Launch the game.
2. Click a block to select it (it gets a thick black border).
3. Click a block **next to it** (up, down, left or right) to swap them.
4. If the swap creates a line of **3 or more** same-colored blocks, they are cleared and you score points.
5. If it does not create a match, the blocks slide back.
6. Click the same block again to deselect it, or click a far away block to move the selection.
7. Press **Restart** for a fresh board and a score of 0.

> Clicks are ignored while an animation is playing.

---

## 🛠️ Technologies Used

| | |
|---|---|
| **Language** | Java |
| **GUI** | Java Swing |
| **Animation** | `javax.swing.Timer` |
| **Concepts** | OOP, 2D arrays, lambdas, event handling (`ActionListener`), separation of concerns |

---

## 📁 Project Structure

```
Mini-Candy-Crash/
│
├── src/
│   ├── Main/
│   │   └── Main.java               Entry point
│   │
│   ├── Config/
│   │   └── GameConfig.java         Board size, colors count, score, animation speed
│   │
│   ├── Model/
│   │   ├── Cell.java               A position on the board (row, col)
│   │   └── Fall.java               A block falling from one row to another
│   │
│   ├── Logic/
│   │   ├── GameBoard.java          Board data and the main logic API
│   │   ├── BoardGenerator.java     Creates a random board with no starting matches
│   │   ├── MatchFinder.java        Finds 3+ matches in rows and columns
│   │   ├── GravityHandler.java     Drops blocks into empty cells
│   │   ├── BlockSpawner.java       Fills empty cells with new blocks
│   │   └── ScoreKeeper.java        Keeps the score
│   │
│   ├── Animation/
│   │   ├── AnimationRunner.java    Timer-based animation engine
│   │   ├── SlideAnimation.java     Slides buttons (swap, fall, refill)
│   │   ├── ButtonMove.java         One button moving from A to B
│   │   ├── ClearAnimation.java     Shrinks matched blocks away
│   │   ├── ClearTarget.java        One block being cleared
│   │   └── Easing.java             Speed curves (smooth, gravity)
│   │
│   ├── UI/
│   │   ├── GameGUI.java            The game window
│   │   ├── BoardPanel.java         The grid of buttons
│   │   ├── ScoreBar.java           Score label and Restart button
│   │   ├── Theme.java              Colors, borders and fonts
│   │   └── CellClickListener.java  Click callback interface
│   │
│   └── Controller/
│       ├── GameController.java     Handles clicks and restart
│       ├── SelectionManager.java   Tracks the selected block
│       └── TurnPlayer.java         Plays one full turn with animations
│
└── README.md
```

---

## 🧠 How a Turn Works

```
Click block A  →  Click neighbour B
                        │
              Does the swap make a match?
               │                     │
              No                    Yes
               │                     │
      Slide there and back     Slide A and B (swap)
       (board unchanged)             │
                                     ▼
                        ┌─► Find matches ──► none? ──► Turn over
                        │          │
                        │          ▼
                        │    Clear them (shrink + score)
                        │          │
                        │          ▼
                        │    Blocks fall down (gravity)
                        │          │
                        │          ▼
                        │    New blocks drop in from the top
                        │          │
                        └──────────┘   (chain reaction)
```

The **Logic** package never touches Swing, and the **UI** package never decides game rules. The **Controller** connects the two.

---

## 🚀 Getting Started

### Requirements

- Java JDK 8 or later
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or just a terminal

### Installation

1. Clone the repository

   ```bash
   git clone https://github.com/sohan-parves/Mini-Candy-Crash.git
   cd Mini-Candy-Crash
   ```

2. Open the project in your favourite Java IDE and mark `src` as the sources root.

3. Run **`Main.Main`** (the `Main` class inside the `Main` package).

### Run from the terminal

```bash
javac -d out $(find src -name "*.java")
java -cp out Main.Main
```

On Windows (PowerShell):

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main.Main
```

---

## ⚙️ Customising the Game

Everything you might want to tweak lives in `src/Config/GameConfig.java`:

| Setting | What it does | Default |
|---|---|---|
| `SIZE` | Board is `SIZE × SIZE` | `10` |
| `COLOR_COUNT` | Number of block colors (max 6 unless you add colors in `Theme`) | `6` |
| `MIN_MATCH` | Blocks needed for a match | `3` |
| `SCORE_PER_BLOCK` | Points for each cleared block | `10` |
| `SWAP_FRAMES` | Swap animation length (fewer = faster) | `12` |
| `CLEAR_FRAMES` | Clear animation length | `10` |
| `FALL_BASE_FRAMES`, `FALL_FRAMES_PER_ROW` | Fall animation length | `8`, `2` |

Block colors are defined in `src/UI/Theme.java`.

---

## 📚 What I Am Learning

- Building graphical interfaces with Java Swing
- Working with 2D arrays, rows and columns
- Handling button events with `ActionListener`
- Splitting a project into packages and classes with a single responsibility
- Separating game logic from the user interface
- Writing frame-by-frame animations with `javax.swing.Timer`
- Solving problems step by step: adjacency, matching, gravity, chain reactions

---

## 🔮 Future Improvements

- [ ] Move counter and timer
- [ ] Levels and target scores
- [ ] Game-over and winning screens
- [ ] Detect when no valid moves are left and reshuffle
- [ ] Hint button
- [ ] Combo score bonus for chain reactions
- [ ] Sound effects
- [ ] Special candies (striped, bomb)
- [ ] High score saving

---

## 👨‍💻 Developer

**Sohan Parves**
Software Engineering Student | Java Learner

[![GitHub](https://img.shields.io/badge/GitHub-sohan--parves-181717?logo=github)](https://github.com/sohan-parves)

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

---

<div align="center">

⭐ If you find this project interesting, consider giving it a star!

</div>
# Kwazam Chess

A Java desktop application that implements **Kwazam Chess**, a custom chess-inspired strategy game, developed using **Object-Oriented Programming (OOP)** principles and the **Model-View-Controller (MVC)** architecture.

This project was developed as part of the **Object-Oriented Analysis and Design (OOAD)** course at Multimedia University (MMU). The application features a graphical user interface built with Java Swing, unique movement rules for different chess pieces, save/load functionality, and a modular design following software engineering best practices.

---

## Project Overview

Kwazam Chess is played on a **5 × 8 chessboard** and introduces five unique chess pieces:

- Ram
- Sau
- Tor
- Biz
- Xor

Each piece has its own movement strategy and validation logic. The game ends when a player successfully captures the opponent's **Sau** piece.

The application was designed with maintainability and extensibility in mind by separating responsibilities into Model, View, and Controller components.

---

# Features

- Interactive Java Swing graphical user interface
- 5 × 8 custom chess board
- Turn-based gameplay
- Individual movement rules for every chess piece
- Move validation using the Strategy Design Pattern
- Piece highlighting when selected
- Save current game
- Load saved game
- Start a new game
- In-game help menu
- About page
- Winner detection
- Responsive board resizing

---

# Software Architecture

The application follows the **Model-View-Controller (MVC)** design pattern.

### Model
Responsible for:

- Board state
- Chess pieces
- Game rules
- Move validation
- Game logic

### View

Responsible for:

- Java Swing GUI
- Chess board rendering
- Piece icons
- Menus
- User interaction

### Controller

Responsible for:

- Processing user input
- Coordinating Model and View
- Managing game flow

---

# 💻 Technologies Used

## Programming Language

- Java

## GUI

- Java Swing

## Software Engineering Concepts

- Object-Oriented Programming (OOP)
- Model-View-Controller (MVC)
- Strategy Design Pattern
- Event-Driven Programming
- File Handling

---

# Requirements

Before running the project, install:

- Java Development Kit (JDK) 11 or above

Verify installation:

```bash
java -version
javac -version
```

---

# Compile the Project

Open Command Prompt inside the **src** folder.

Compile:

```bash
javac -d out controller\*.java model\*.java view\*.java
```

Copy image resources:

```bash
xcopy /E /I Images out\Images
```

Run:

```bash
java -cp out view.Main
```

---

# Gameplay

1. Blue moves first.
2. Click a piece to select it.
3. The selected piece is highlighted.
4. Click a valid destination square.
5. Continue until one player's Sau piece is captured.

---

# Menu Functions

- New Game
- Save Game
- Load Game
- How to Play
- About
- Exit

---

## Screenshots

### Game Page

![Main](screenshots/game.png)

### Menu

![Menu](screenshots/menu.png)

---

# Author

Muhammad Luqman bin Abdul Ghafar

Bachelor of Computer Science (Hons.) Cybersecurity

Multimedia University (MMU)
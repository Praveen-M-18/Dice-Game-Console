# Dice-Game-Console

A simple **Java console-based two-player dice game** where each player rolls two six-sided dice. The player with the highest total score wins!

## 📌 Features

* 🎮 Two-player dice game
* 🎲 Each player rolls two dice
* ➕ Dice values are added to calculate the player's score
* 🏆 The player with the higher score wins
* 📖 Built-in game rules
* 🚪 Option to exit the game
* 🖥️ Simple console-based interface
* 🎨 ASCII-style dice display

## 🎯 Game Rules

1. The game is played between **two players**.
2. Each player gets **two standard six-sided dice**.
3. A player enters `roll` to roll the dice.
4. The values of both dice are added to the player's total.
5. Both players take their turns.
6. When Player 1 chooses `0`, the final scores are displayed.
7. The player with the higher score wins.
8. If both players have the same score, the game ends in a tie.

## 🛠️ Technologies Used

* **Java**
* `java.util.Random`
* `java.util.Scanner`
* Java console / terminal

## 📁 Project Structure

```text
Dice-Game/
│
├── src/
│   └── Dice/
│       ├── DiceMain.java
│       ├── DiceModel.java
│       └── DiceService.java
│
├── .gitignore
└── README.md
```

### Classes

#### `DiceMain.java`

Contains the main menu and starts the game.

Available options:

```text
1) Play
2) Rules
3) Exit
```

#### `DiceModel.java`

Contains the ASCII representations of dice faces from **1 to 6**.

#### `DiceService.java`

Contains the main game logic, including:

* Dice rolling
* Player scores
* Game rules
* Winner calculation
* Player turns

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/Dice-Game.git
```

### 2. Open the project

Open the project in your preferred Java IDE, such as:

* IntelliJ IDEA
* Eclipse
* VS Code
* NetBeans

### 3. Run the program

Run:

```text
DiceMain.java
```

Make sure you are using a compatible Java version that supports the syntax used in the project.

## 🎮 Example Gameplay

```text
WELCOME TO DICE GAME

1) Play
2) Rules
3) Exit

1

Player 1
Enter (roll) to make the dice roll
(0) to exit

roll

-------
|     |
|  ●  |
|     |
-------

-------
|●    |
|     |
|    ●|
-------

Player 2
Enter roll to make the dice roll

roll

-------
|●   ●|
|     |
|●   ●|
-------

-------
|●   ●|
|  ●  |
|●   ●|
-------

Player 1 Wins
```

## 🚀 Future Improvements

Some possible improvements for future versions:

* Add a score display after every round
* Allow players to choose their names
* Add multiple rounds
* Add a replay option
* Improve input validation
* Add a graphical user interface
* Add unit tests
* Add configurable number of dice

## 👨‍💻 Author

**Your Name**

If you found this project useful, feel free to ⭐ the repository!

## 📄 License

This project is open source and available for learning and personal use.

# CODSOFT — Java Development Internship

This repository contains my submission for the **CODSOFT Java Development Internship**.
The internship requires completing at least 3 tasks; all **5 tasks** are implemented here as
console-based Java applications.

Each task lives in its own folder and is self-contained (plain Java, no external build tools
or third-party libraries — only the JDK is required).

## Tasks

| # | Task | Folder | Main class |
|---|------|--------|-----------|
| 1 | Number Game | [`Task1_NumberGame`](Task1_NumberGame) | `NumberGame` |
| 2 | Student Grade Calculator | [`Task2_StudentGradeCalculator`](Task2_StudentGradeCalculator) | `StudentGradeCalculator` |
| 3 | ATM Interface | [`Task3_ATM`](Task3_ATM) | `ATMApp` |
| 4 | Currency Converter | [`Task4_CurrencyConverter`](Task4_CurrencyConverter) | `CurrencyConverter` |
| 5 | Student Management System | [`Task5_StudentManagementSystem`](Task5_StudentManagementSystem) | `StudentManagementApp` |

### Task 1 — Number Game
A number guessing game. Generates a random number in a range (1–100), takes the user's
guesses with *too high / too low* feedback, limits attempts per round, supports multiple
rounds, and tracks a score across rounds.

### Task 2 — Student Grade Calculator
Takes marks (out of 100) for any number of subjects, then computes the total marks,
average percentage, and an overall letter grade, and prints a formatted result card.

### Task 3 — ATM Interface
An ATM simulation built from three classes — `BankAccount` (stores the balance and PIN),
`ATM` (withdraw / deposit / check balance with validation and a transaction log), and
`ATMApp` (the interactive menu). PIN-protected. **Demo PIN: `1234`.**

### Task 4 — Currency Converter
Lets the user pick a base and target currency and converts an amount using **real-time
exchange rates** fetched from the free [open.er-api.com](https://open.er-api.com) API
(no API key required). Uses the built-in `java.net.http.HttpClient`.
*Requires an internet connection.*

### Task 5 — Student Management System
Add, edit, search, remove and list students (name, roll number, grade). Records are
**persisted to a CSV file** (`students.csv`) so they survive between runs. Includes input
validation and unique roll-number enforcement.

## How to Run

You need **JDK 8+** (developed and tested with JDK 21). From a task folder:

```bash
# Example: Task 1
cd Task1_NumberGame
javac NumberGame.java
java NumberGame
```

The same pattern works for every task — compile the `.java` files in the folder, then run
the main class listed in the table above. For example:

```bash
cd Task3_ATM
javac *.java
java ATMApp
```

## Author

Submitted as part of the CODSOFT Java Development Internship.

\#codsoft #internship #java

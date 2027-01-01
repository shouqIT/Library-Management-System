# Library Management System

A Java-based Library Management System that reads library data and borrowing commands from `input.txt`, creates book, member, and borrowing-record objects, calculates fines, and writes a detailed report to `LibraryDB.txt`.

## Features

- Stores book details: ISBN, title, author, and publication year.
- Stores member details: member ID, first name, last name, and birth year.
- Defines fine rules for late returns, damaged books, and lost books.
- Processes borrowing records using book ISBNs and member IDs.
- Calculates a final fine using the base fine and the additional conditions implemented in the program.
- Prints each borrowing record and a total-borrows summary for every member.

## Technologies and Concepts

- **Language:** Java
- **IDE:** Visual Studio Code (VS Code)- **Java source compatibility:** 8
- **OOP:** Classes, objects, constructors, encapsulation, getters/setters, and `toString()` method overriding.
- **Arrays:** One-dimensional arrays and a ragged two-dimensional array.
- **File handling:** Reads from `input.txt` and writes to `LibraryDB.txt`.
- **Control structures:** Loops, conditionals, and searching through arrays.

## Project Structure

```text
Library_System/
├── src/
│   └── Library_System/
│       ├── Book.java
│       ├── BorrowRecord.java
│       ├── LibrarySystem.java
│       └── Member.java
├── nbproject/
│   ├── build-impl.xml
│   ├── genfiles.properties
│   ├── project.properties
│   └── project.xml
├── input.txt
├── build.xml
├── manifest.mf
└── README.md
```

`LibraryDB.txt` is generated when the program runs; it does not need to be included in the repository.

## Fine Calculation

The program first selects a base fine from the fine rule associated with the borrowing record's fine code and severity level. `BorrowRecord.CalculateFinalFine()` then applies these additional amounts:

| Condition in the code | Additional fine |
|---|---:|
| Member is under 18, using `2026 - birthYear` | 100 |
| Book publication year is before 2000 | 50 |

The calculation is:

```text
Final Fine = Base Fine + Applicable Additional Fines
```

The `returnedOnTime` value is displayed in the borrowing record. In the current implementation, it does not change the fine calculation.

## Input File

The program reads whitespace-separated data from `input.txt`.

The first four numbers represent:

1. Number of books
2. Number of members
3. Number of fine types
4. Number of borrowing records

The commands that follow are:

| Command | Format |
|---|---|
| `AddFineRule` | `AddFineRule <fineCode> <numberOfLevels> <fine values...>` |
| `AddBook` | `AddBook <ISBN> <title> <author> <publicationYear>` |
| `AddMember` | `AddMember <memberID> <firstName> <lastName> <birthYear>` |
| `IssueBorrow` | `IssueBorrow <ISBN> <memberID> <fineCode> <severity> <returnedOnTime>` |
| `Quit` | Stops command processing |

Fine codes supported by the program:

- `LateReturn`
- `DamagedBook`
- `LostBook`

**Input limitation:** The program uses `Scanner.next()`, so titles, author names, and member names must each be entered as a single token without spaces.



## Main Classes

- **`Book`** — Represents a book and stores its ISBN, title, author, and publication year.
- **`Member`** — Represents a library member and stores their ID, first name, last name, and birth year.
- **`BorrowRecord`** — Stores borrowing details, calculates the final fine, and formats the record using `toString()`.
- **`LibrarySystem`** — Contains the `main` method, reads input commands, creates objects, processes borrowing records, and writes the report.

---

*Developed as part of a Java programming course project to practice object-oriented programming and file handling.*

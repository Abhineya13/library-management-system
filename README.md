# Library Management System

A simple Java command-line application for managing a small library catalogue.

## Features

- Add books with unique numeric IDs, titles and authors.
- List books and their availability.
- Search by title or author (case-insensitive).
- Borrow and return books, with checks for invalid IDs and repeated transactions.
- Validate menu choices and required fields.

## Run locally

Requires JDK 8 or newer. No external dependencies.

```bash
javac LibraryManagementSystem.java
java LibraryManagementSystem
```

Choose option 1 to add a book, option 4 to borrow it using its ID, and option 5 to return it. Option 2 displays the catalogue and availability.

## Concepts demonstrated

Object-oriented programming, encapsulation, maps, loops, input validation and exception handling.

## Scope

The catalogue is stored in memory and resets when the program exits. This keeps the project focused on core Java concepts rather than databases or frameworks.

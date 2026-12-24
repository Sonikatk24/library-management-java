# Library Management System (Java)

> Console application for managing books, members, loans and late fines, written in plain Java.

## About

Models a small library: add books and members, issue and return books, search the catalogue and calculate fines. Business rules are kept in a separate `Library` class so they can be tested without the menu.

## Features

- Issue and return books with due dates (14-day loan)
- Late fine of Rs. 2 per day
- Maximum 3 active loans per member
- Case-insensitive search by title or author
- Interactive menu and a scripted `--demo` mode
- Dependency-free tests

## Tech stack

Java 17+ (tested on Java 21), no external libraries

## Project structure

```text
library-management-java/
├── src/library/
│   ├── Book.java  Member.java  Loan.java
│   ├── Library.java      # business rules
│   └── Main.java         # menu + demo
├── test/LibraryTests.java
└── results/
    ├── demo-output.txt
    └── test-output.txt
```

## How to run

```bash
mkdir -p out
javac -d out src/library/*.java
java -cp out library.Main          # interactive menu
java -cp out library.Main --demo   # scripted scenario
```

## Results

Output of the scripted demo (fixed dates, so it is reproducible) and of the test run.

**Demo run**

![Demo run - screenshot](results/demo-screenshot.png)

<details>
<summary>Text version of the output</summary>

```text
== Catalogue ==
#1 Clean Code                   Robert C. Martin     Available
#2 Introduction to Algorithms   Thomas H. Cormen     Available
#3 Effective Java               Joshua Bloch         Available
#4 Database System Concepts     Abraham Silberschatz Available
#5 Head First Java              Kathy Sierra         Available

== Issue books on 2026-11-02 ==
Asha has 2 active loans; due date 2026-11-16

== Rules being enforced ==
Issue book #1 to Ravi -> Book is already issued
4th book for Asha -> Member already has 3 books

== Returns ==
Book #1 returned on time (day 10): fine Rs. 0
Book #2 returned 6 days late (day 20): fine Rs. 12

== Search "java" ==
#3 Effective Java               Joshua Bloch         Issued
#5 Head First Java              Kathy Sierra         Available
```

</details>

**Test run**

![Test run - screenshot](results/tests-screenshot.png)

<details>
<summary>Text version of the output</summary>

```text
PASS  issued book becomes unavailable
PASS  cannot issue the same book twice
PASS  on-time return has no fine
PASS  5 days late costs Rs. 10
PASS  returning a book that is not issued fails
PASS  max 3 active loans per member
PASS  search is case-insensitive
All tests passed
```

</details>

### What the results show

- A book returned 6 days after its due date is charged Rs. 12 (6 x Rs. 2).
- The rules for double-issuing a book and exceeding 3 loans are enforced and tested.

## Tests

```bash
mkdir -p out test-out
javac -d out src/library/*.java
javac -cp out -d test-out test/LibraryTests.java
java -cp out:test-out LibraryTests          # use ';' instead of ':' on Windows
```

## Notes and limitations

- Data is kept in memory, so it is lost when the program exits.

## Possible improvements

- Persist data with MySQL via JDBC
- Add member fines history
- Swing or JavaFX interface

## Author

Sonika T K - [@Sonikatk24](https://github.com/Sonikatk24)

## License

MIT License. See [LICENSE](LICENSE).

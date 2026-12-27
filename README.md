# Java Data Structures & Algorithms

A collection of Data Structures and Algorithms implemented in Java for learning, practice, and interview preparation.

This repository contains clean Java implementations with a focus on logic, time complexity, and space complexity.

---

## Table of Contents

- [Topics Covered](#topics-covered)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Java Version](#java-version)
- [Installation](#installation)
- [Setup Project](#setup-project)
- [How to Run](#how-to-run)
- [Run Using IntelliJ IDEA](#run-using-intellij-idea)
- [Run Using VS Code](#run-using-vs-code)
- [Run Using Command Line](#run-using-command-line)
- [Run Using Maven](#run-using-maven)
- [Common Errors](#common-errors)
- [Author](#author)

---

## Topics Covered

| Topic | Description |
|---|---|
| Arrays | Searching, Sorting, Two Pointers, Sliding Window |
| Strings | Palindrome, Anagram, Pattern Matching |
| Linked List | Singly, Doubly, Reverse, Cycle Detection |
| Stack | Stack using Queue, Min Stack, Balanced Parentheses |
| Queue | Queue using Stack, Circular Queue, Deque |
| Tree | Binary Tree, BST, Traversals, LRU Cache, LFU Cache |
| Graph | BFS, DFS, Shortest Path, Topological Sort |
| Heap | Min Heap, Max Heap, Top K Elements |
| Hashing | HashMap, HashSet, Frequency Problems |
| Recursion | Backtracking, Subsets, Permutations |
| Dynamic Programming | Knapsack, LIS, LCS, Fibonacci |
| Interview 2026 | Frequently asked Java interview problems |

---

## Project Structure

```text
DataStructure/
├── README.md
├── pom.xml                  # if Maven project
└── src/
    └── main/
        └── java/
            └── com/
                └── datastructure/
                    ├── arrays/
                    ├── linkedlist/
                    ├── stack/
                    ├── queue/
                    ├── tree/
                    │   ├── LRUCache.java
                    │   └── LFUCache.java
                    ├── graph/
                    ├── heap/
                    ├── dynamicprogramming/
                    └── interview2026/
                        └── ThreadSafeStackUsingQueues.java
```

---

## Prerequisites

Before running this project, install the following:

| Software | Version | Required |
|---|---|---|
| Java JDK | 17 or above, 21 recommended | Yes |
| Git | Latest | Yes |
| IntelliJ IDEA / VS Code / Eclipse | Latest | Yes, any one |
| Maven | 3.8 or above | Optional |
| Gradle | 8 or above | Optional |

---

## Java Version

This project uses:

```text
Java 17+
Recommended: Java 21 LTS
```

Download JDK from:

- Oracle JDK: https://www.oracle.com/java/technologies/downloads/
- OpenJDK / Temurin: https://adoptium.net/

Check Java version after installation:

```bash
java -version
javac -version
```

Expected output example:

```text
java version "21.0.x"
javac 21.0.x
```

If `javac` is not recognized, set `JAVA_HOME` and add JDK `bin` folder to `PATH`.

Windows example:

```text
JAVA_HOME = C:\Program Files\Java\jdk-21
PATH = %JAVA_HOME%\bin
```

---

## Installation

### 1. Install Git

Download Git:

```text
https://git-scm.com/downloads
```

Check Git version:

```bash
git --version
```

### 2. Install Maven (Optional)

Download Maven:

```text
https://maven.apache.org/download.cgi
```

Check Maven version:

```bash
mvn -version
```

### 3. Install IDE

- IntelliJ IDEA: https://www.jetbrains.com/idea/download/
- VS Code: https://code.visualstudio.com/
- Eclipse: https://www.eclipse.org/downloads/

For VS Code, install this extension:

```text
Extension Pack for Java
```

---

## Setup Project

Clone the repository:

```bash
git clone https://github.com/Adish786/DataStructure.git
```

Go to project folder:

```bash
cd DataStructure
```

Check files:

```bash
# Windows
dir

# Mac / Linux
ls
```

---

## How to Run

You can run this project in 4 ways:

1. IntelliJ IDEA
2. VS Code
3. Command Line
4. Maven

---

## Run Using IntelliJ IDEA

1. Open IntelliJ IDEA
2. Click `Open`
3. Select `DataStructure` folder
4. Wait for indexing to complete
5. Set Project SDK to Java 17 or 21
    - `File > Project Structure > Project > SDK`
6. Open any Java file, for example:

```text
src/main/java/com/datastructure/tree/LRUCache.java
```

7. Click the green **Run** button next to the `main` method

---

## Run Using VS Code

1. Open VS Code
2. Click `File > Open Folder`
3. Select `DataStructure` folder
4. Install `Extension Pack for Java`
5. Open any Java file
6. Click **Run** above the `main` method

---

## Run Using Command Line

### Compile Single File

Example: LRU Cache

```bash
javac -d out src/main/java/com/datastructure/tree/LRUCache.java
```

### Run Single File

```bash
java -cp out com.datastructure.tree.LRUCache
```

### Compile Another Example

```bash
javac -d out src/main/java/com/datastructure/interview2026/ThreadSafeStackUsingQueues.java
java -cp out com.datastructure.interview2026.ThreadSafeStackUsingQueues
```

### Compile All Java Files

Windows PowerShell:

```powershell
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } | Out-File -Encoding ascii sources.txt
javac -d out "@sources.txt"
```

Mac / Linux:

```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
```

---

## Run Using Maven

Use this only if `pom.xml` file is present in the project.

Compile project:

```bash
mvn clean compile
```

Run a specific class:

```bash
mvn exec:java -Dexec.mainClass="com.datastructure.tree.LRUCache"
```

Run tests, if available:

```bash
mvn test
```

---

## Common Errors

### 1. javac is not recognized

Java JDK is not installed or `PATH` is not set.

Solution:

```bash
java -version
javac -version
```

Install JDK 17 or 21 and set `JAVA_HOME`.

### 2. Could not find or load main class

Wrong package name or wrong run command.

Correct format:

```bash
java -cp out com.datastructure.tree.LRUCache
```

Do not use `.java` at the end while running.

### 3. Package does not match folder

Folder path and package must match.

Example file path:

```text
src/main/java/com/datastructure/tree/LRUCache.java
```

Package inside file must be:

```java
package com.datastructure.tree;
```

### 4. No main method

Only files with `main` method can run directly.

```java
public static void main(String[] args) {
    // code
}
```

---

## Learning Path

Recommended order:

1. Arrays and Strings
2. Linked List
3. Stack and Queue
4. Hashing
5. Tree and BST
6. Heap
7. Graph
8. Recursion and Backtracking
9. Dynamic Programming
10. Interview Problems

For every problem, focus on:

- Problem understanding
- Brute force approach
- Optimized approach
- Time complexity
- Space complexity
- Edge cases

---

## Complexity Cheat Sheet

| Data Structure | Access | Search | Insert | Delete |
|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) |
| Linked List | O(n) | O(n) | O(1) | O(1) |
| Stack | O(n) | O(n) | O(1) | O(1) |
| Queue | O(n) | O(n) | O(1) | O(1) |
| HashMap | O(1) avg | O(1) avg | O(1) avg | O(1) avg |
| BST | O(log n) | O(log n) | O(log n) | O(log n) |
| Heap | O(1) peek | O(n) | O(log n) | O(log n) |

---

## Contributing

Contributions are welcome.

1. Fork the repository
2. Create a new branch
3. Add your solution with proper package and comments
4. Commit your changes
5. Push and create a Pull Request

```bash
git checkout -b feature/new-problem
git add .
git commit -m "Add new data structure problem"
git push origin feature/new-problem
```

---

## Author

**Adish Ansari**

- GitHub: https://github.com/Adish786
- Repository: https://github.com/Adish786/DataStructure

---

## License

This project is created for learning and interview preparation purposes.
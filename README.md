# Library Management System

A production-quality, in-memory Library Management System written in Java. This project demonstrates strong adherence to OOP principles, SOLID design, and common design patterns.

## 📌 Project Overview
The system allows librarians to manage books, patrons, and lending operations across multiple branches. It includes advanced features like a reservation system (Observer pattern) and a recommendation engine (Strategy pattern).

## 🚀 Features
- **Book Management**: Add, remove, update, and search books by Title, Author, or ISBN.
- **Patron Management**: Register patrons and track borrowing history.
- **Lending System**: Checkout and return books with due date tracking.
- **Multi-Branch Support**: Manage multiple library branches and transfer books between them.
- **Reservation System**: Patrons can reserve borrowed books and get notified when they become available.
- **Recommendation System**: Suggests books based on a patron's reading history.

## 🏗 Architecture & Design Patterns
The project follows a clean architecture with separation of concerns:
- **Models**: POJOs representing entities (`Book`, `Patron`, `LibraryBranch`, `Loan`).
- **Services**: Business logic (`BookService`, `PatronService`, `LendingService`, `InventoryService`).
- **Patterns**:
    - **Singleton**: `LibrarySystem` ensures a single point of access to services.
    - **Factory**: `LibraryFactory` simplifies object creation.
    - **Observer**: Notifies patrons when reserved books are returned.
    - **Strategy**: Enables interchangeable recommendation algorithms (`AuthorRecommendationStrategy`).

## 🛠 Tech Stack
- **Language**: Java 17+
- **Build Tool**: Maven
- **Logging**: SLF4J (Simple)
- **Testing**: JUnit 5

## 🏃 How to Run
1.  **Prerequisites**: Java 17+ and Maven installed.
2.  **Clone the repository**.
3.  **Build the project**:
    ```bash
    mvn clean install
    # OR with Gradle
    gradle build
    ```
4.  **Run the demo**:
    ```bash
    mvn exec:java -Dexec.mainClass="com.library.system.Main"
    # OR with Gradle
    gradle run
    ```

## 🖥️ Running in IntelliJ IDEA
1.  **Open** IntelliJ IDEA.
2.  Select **Open** and navigate to the project folder `LIBRARY MANAGEMENT SYSTEM.AG`.
3.  Select the `pom.xml` (Maven) or `build.gradle` (Gradle) file and choose **Open as Project**.
4.  Wait for IntelliJ to index the files and download any dependencies.
5.  Navigate to `src/main/java/com/library/system/Main.java`.
6.  Right-click anywhere in the file and select **Run 'Main.main()'**.

## 📂 Project Structure
```
src/main/java/com/library/system
├── Main.java                 # Entry point
├── manager
│   └── LibrarySystem.java    # Singleton Manager
├── model                     # Data Entities
│   ├── Book.java
│   ├── LibraryBranch.java
│   ├── Loan.java
│   └── Patron.java
├── patterns                  # Design Patterns
│   ├── factory
│   ├── observer
│   └── strategy
├── service                   # Business Logic
│   ├── BookService.java
│   ├── InventoryService.java
│   ├── Lendable.java
│   ├── LendingService.java
│   ├── PatronService.java
│   └── Searchable.java
```

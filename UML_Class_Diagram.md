```mermaid
classDiagram
    class LibrarySystem {
        -static LibrarySystem instance
        -BookService bookService
        -PatronService patronService
        -LendingService lendingService
        -InventoryService inventoryService
        +static getInstance() LibrarySystem
    }

    class Book {
        -String title
        -String author
        -String isbn
        -BookStatus status
        -LibraryBranch branch
        -List~Observer~ observers
        +registerObserver(Observer)
        +removeObserver(Observer)
        +notifyObservers()
    }

    class Patron {
        -String name
        -String id
        -List~Loan~ borrowingHistory
        +update(String message)
    }

    class LibraryBranch {
        -String name
        -String address
        -List~Book~ inventory
        +addBook(Book)
        +removeBook(Book)
    }

    class Loan {
        -Book book
        -Patron patron
        -LocalDate dueDate
        -LocalDate returnDate
    }

    class BookService {
        -List~Book~ allBooks
        +searchByTitle(String)
        +searchByAuthor(String)
    }

    class LendingService {
        +checkoutBook(Book, Patron)
        +returnBook(Book, Patron)
    }

    class InventoryService {
        +transferBook(Book, Branch, Branch)
    }

    class Observer {
        <<interface>>
        +update(String message)
    }

    class Subject {
        <<interface>>
        +registerObserver(Observer)
        +notifyObservers()
    }

    class RecommendationStrategy {
        <<interface>>
        +recommend(Patron, List~Book~)
    }

    class AuthorRecommendationStrategy {
        +recommend(Patron, List~Book~)
    }

    LibrarySystem --> BookService
    LibrarySystem --> PatronService
    LibrarySystem --> LendingService
    LibrarySystem --> InventoryService
    
    Book ..|> Subject
    Patron ..|> Observer
    Book --> LibraryBranch
    Patron --> Loan
    Loan --> Book
    
    AuthorRecommendationStrategy ..|> RecommendationStrategy
    
    LendingService ..> Loan : creates
    InventoryService ..> LibraryBranch : manages
```

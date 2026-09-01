# 🎬 Digital Content Management System

A Java-based **Digital Content Management System** built with **JPA, Hibernate, PostgreSQL, and Maven**, demonstrating practical usage of **JPA inheritance** and several important **Behavioral Design Patterns**.

The project is designed to manage different types of digital content such as **Articles, Videos, and Podcasts**, while demonstrating polymorphism, persistence, recommendation strategies, administrative commands, and content lifecycle management.

---

## 🚀 Features

* ✅ JPA/Hibernate-based persistence
* ✅ PostgreSQL database integration
* ✅ JPA `JOINED` inheritance strategy
* ✅ Polymorphic queries
* ✅ Generic repository for all content types
* ✅ CRUD operations
* ✅ Strategy Design Pattern
* ✅ Command Design Pattern
* ✅ State Design Pattern
* ✅ Runtime recommendation algorithm switching
* ✅ Command execution and undo functionality
* ✅ Content lifecycle management
* ✅ Transaction management
* ✅ Singleton `EntityManagerFactory`
* ✅ Automatic creation timestamp
* ✅ Clean package structure
* ✅ Maven-based project

---

# 🛠️ Technologies

| Technology    | Version / Usage               |
| ------------- | ----------------------------- |
| Java          | 21                            |
| JPA           | Jakarta Persistence 3.1       |
| Hibernate     | 6.5.2.Final                   |
| PostgreSQL    | Database                      |
| Maven         | Build & Dependency Management |
| JUnit         | Testing                       |
| IntelliJ IDEA | Development Environment       |

---

# 🏗️ Project Architecture

The project is organized into several packages, each responsible for a specific part of the application.

```text
src
└── main
    └── java
        └── ir.reza.content
            │
            ├── command
            │   ├── Command.java
            │   ├── PublishCommand.java
            │   ├── UpdateTitleCommand.java
            │   └── CommandInvoker.java
            │
            ├── entity
            │   ├── BaseEntity.java
            │   ├── Content.java
            │   ├── Article.java
            │   ├── Video.java
            │   ├── Podcast.java
            │   └── ContentStatus.java
            │
            ├── recommendation
            │   ├── RecommendationStrategy.java
            │   ├── RecommendationService.java
            │   ├── NewestContentStrategy.java
            │   └── MostViewedContentStrategy.java
            │
            ├── repository
            │   └── ContentRepository.java
            │
            ├── state
            │   ├── ContentState.java
            │   ├── DraftState.java
            │   ├── ReviewState.java
            │   ├── PublishedState.java
            │   └── ArchivedState.java
            │
            ├── util
            │   └── HibernateUtil.java
            │
            └── Main.java
```

---

# 🧬 Domain Model

The system has a common abstract `Content` entity with three concrete subclasses:

```text
                    BaseEntity
                        │
                        ▼
                     Content
                    /   |    \
                   /    |     \
                  ▼     ▼      ▼
              Article  Video  Podcast
```

### Article

Contains:

* `title`
* `duration`
* `wordCount`
* `category`

### Video

Contains:

* `title`
* `duration`
* `resolution`
* `format`

### Podcast

Contains:

* `title`
* `duration`
* `audioBitrate`
* `hostName`

The common `Content` entity also contains:

* `id`
* `createdAt`
* `title`
* `duration`
* `viewCount`
* `status`

---

# 🧬 JPA Inheritance

The project uses:

```java
@Inheritance(strategy = InheritanceType.JOINED)
```

The `JOINED` strategy was selected because it keeps common fields in the parent table while storing subclass-specific fields in separate tables.

Conceptually, the database looks like:

```text
content
 ├── id
 ├── title
 ├── duration
 ├── viewCount
 └── status

article
 ├── id
 ├── wordCount
 └── category

video
 ├── id
 ├── resolution
 └── format

podcast
 ├── id
 ├── audioBitrate
 └── hostName
```

### Why JOINED?

Compared with `SINGLE_TABLE`:

* Avoids a large table containing many nullable columns.
* Better represents the inheritance hierarchy.
* Keeps subclass-specific data separated.

Compared with `TABLE_PER_CLASS`:

* Common fields are not duplicated across subclass tables.
* Polymorphic queries can be handled through the parent hierarchy.

### Polymorphic Query

The repository can query the parent type:

```java
SELECT c FROM Content c
```

and Hibernate returns:

```text
Article
Video
Podcast
```

as `Content` objects.

This demonstrates **polymorphism in JPA**.

---

# 🗄️ Repository Layer

The project uses a single:

```text
ContentRepository
```

instead of creating separate repositories for `Article`, `Video`, and `Podcast`.

The repository provides:

* `save()`
* `findById()`
* `findAll()`
* `update()`
* `delete()`

Example:

```java
List<Content> contents = repository.findAll();
```

Because `Article`, `Video`, and `Podcast` inherit from `Content`, the repository can work with all of them polymorphically.

### Repository Responsibility

The repository is responsible only for **persistence operations**.

Business logic is kept outside the repository.

This separation makes the code easier to maintain and extend.

---

# 🎯 Strategy Pattern

The recommendation system uses the **Strategy Design Pattern**.

The application supports multiple recommendation algorithms:

```text
RecommendationStrategy
        │
        ├── NewestContentStrategy
        │
        └── MostViewedContentStrategy
```

### Newest Content

Sorts content by:

```java
createdAt
```

and recommends the newest content first.

### Most Viewed Content

Sorts content by:

```java
viewCount
```

and recommends the most viewed content first.

### Runtime Switching

The strategy can be changed at runtime:

```java
recommendationService.setStrategy(
    new MostViewedContentStrategy()
);
```

This means the client does not need to change its main logic when the recommendation algorithm changes.

### Benefits

* Loose coupling
* Easy extension
* Runtime algorithm switching
* Better maintainability
* Follows the **Open/Closed Principle**

For example, a future strategy can be added:

```text
TrendingContentStrategy
```

without modifying the existing strategies.

---

# 🎮 Command Pattern

Administrative operations are implemented using the **Command Design Pattern**.

Current commands include:

```text
Command
   │
   ├── PublishCommand
   │
   └── UpdateTitleCommand
```

The `CommandInvoker` executes commands without knowing how the operation is implemented.

Example:

```java
invoker.setCommand(
    new PublishCommand(article)
);

invoker.execute();
```

Undo is also supported:

```java
invoker.undo();
```

### Example

```text
Before Publish: DRAFT
After Publish: PUBLISHED
After Undo: DRAFT
```

For title updates:

```text
Before Title Update: Introduction to Java
After Title Update: Advanced Java
After Title Undo: Introduction to Java
```

### Why Command?

Command separates:

* **What operation should happen**
* **How the operation is performed**
* **Who invokes the operation**

This improves flexibility and makes operations easy to extend with new commands.

### SRP

The Command Pattern also supports the **Single Responsibility Principle**.

For example:

```text
PublishCommand
```

is responsible for publishing and undoing a publish operation.

```text
UpdateTitleCommand
```

is responsible for updating and undoing a title change.

The `CommandInvoker` only manages command execution.

Each class therefore has a focused responsibility.

---

# 🔄 State Pattern

The content lifecycle is implemented using the **State Design Pattern**.

A content item can move through different states:

```text
        ┌─────────────┐
        │    DRAFT    │
        └──────┬──────┘
               │
               ▼
        ┌─────────────┐
        │   REVIEW    │
        └──────┬──────┘
               │
               ▼
        ┌─────────────┐
        │  PUBLISHED  │
        └──────┬──────┘
               │
               ▼
        ┌─────────────┐
        │   ARCHIVED  │
        └─────────────┘
```

The states are represented by:

```text
ContentState
   │
   ├── DraftState
   ├── ReviewState
   ├── PublishedState
   └── ArchivedState
```

Each state controls which operations are allowed.

For example:

```text
DRAFT
  ↓
REVIEW
  ↓
PUBLISHED
  ↓
ARCHIVED
```

The `Content` class does not need a large collection of:

```java
if
else if
else
```

statements to determine what should happen.

Instead, behavior is delegated to the current state.

### Benefits

* Lower coupling
* Cleaner `Content` class
* Easier maintenance
* Easier addition of new states
* State-specific behavior is encapsulated

For example, if a future state such as:

```text
SUSPENDED
```

is introduced, its behavior can be implemented in a separate state class.

---

# ⏱️ Entity Lifecycle

The base entity automatically stores the creation timestamp.

```java
@PrePersist
protected void onCreate() {
    createdAt = LocalDateTime.now();
}
```

This means `createdAt` is automatically initialized before the entity is persisted.

The `BaseEntity` is declared as:

```java
@MappedSuperclass
```

so it does not create its own database table.

Its fields are inherited by the entity classes.

---

# 🔐 Hibernate Utility

`HibernateUtil` provides centralized management for JPA/Hibernate.

Responsibilities include:

* Creating the `EntityManagerFactory`
* Creating `EntityManager`
* Managing transactions
* Commit
* Rollback
* Closing `EntityManager`

The `EntityManagerFactory` is created only once using the **Singleton Pattern**.

This prevents unnecessary creation of multiple factories.

---

# 🔁 Transaction Management

Instead of repeating transaction boilerplate throughout the project:

```java
entityManager.getTransaction().begin();

...

entityManager.getTransaction().commit();
```

the project centralizes transaction handling inside:

```text
HibernateUtil
```

Example:

```java
hibernateUtil.executeInTransaction(entityManager -> {
    entityManager.persist(content);
});
```

This keeps repository code cleaner and reduces duplicated infrastructure code.

---

# ▶️ Application Demo

The `Main` class demonstrates the complete system.

The application:

### 1. Initializes the Repository

```text
Repository initialized successfully.
```

### 2. Creates Content

```text
Article created: Introduction to Java
Video created: Hibernate Tutorial
Podcast created: Java Podcast
```

### 3. Persists Content

All content is stored in PostgreSQL.

### 4. Finds Content By ID

```text
Article -> Introduction to Java
```

### 5. Executes a Polymorphic Query

```text
Article -> Introduction to Java
Video -> Hibernate Tutorial
Podcast -> Java Podcast
```

### 6. Recommends Newest Content

```text
Podcast -> Java Podcast
Video -> Hibernate Tutorial
Article -> Introduction to Java
```

### 7. Switches Recommendation Strategy

The algorithm is changed at runtime from:

```text
Newest
```

to:

```text
Most Viewed
```

Result:

```text
Video -> Hibernate Tutorial | Views: 500
Podcast -> Java Podcast       | Views: 300
Article -> Introduction to Java | Views: 150
```

### 8. Executes Publish Command

```text
Before Publish: DRAFT
After Publish: PUBLISHED
After Undo: DRAFT
```

### 9. Executes Update Title Command

```text
Before Title Update: Introduction to Java
After Title Update: Advanced Java
After Title Undo: Introduction to Java
```

### 10. Demonstrates Content Lifecycle

```text
Initial State: DRAFT
After Submit For Review: REVIEW
After Approval: PUBLISHED
After Archive: ARCHIVED
```

---

# ⚙️ Setup & Installation

## 1. Clone the Repository

```bash
git clone https://github.com/A1Reza/digital-content-management-system.git
```

```bash
cd digital-content-management-system
```

## 2. Configure PostgreSQL

Create a PostgreSQL database for the project.

Example:

```sql
CREATE DATABASE digital_content;
```

Then configure the database connection inside:

```text
src/main/resources/META-INF/persistence.xml
```

Set your own:

```text
database URL
username
password
```

> ⚠️ Never commit your real database password to GitHub.

## 3. Build the Project

Using Maven:

```bash
mvn clean install
```

## 4. Run the Application

Run:

```text
Main.java
```

from IntelliJ IDEA.

---

# 📦 Maven

The project uses Maven for dependency management.

Build the project with:

```bash
mvn clean install
```

Run tests with:

```bash
mvn test
```

---

# 🧪 Example Output

```text
==============================================
   DIGITAL CONTENT MANAGEMENT SYSTEM
==============================================

[2] Creating Content...
----------------------------------------------
Article created: Introduction to Java
Video created: Hibernate Tutorial
Podcast created: Java Podcast

[3] Persisting Content...
----------------------------------------------
All content persisted successfully.

[4] Find Content By ID
----------------------------------------------
Article -> Introduction to Java | ID: 1

[5] Polymorphic Query
----------------------------------------------
Article -> Introduction to Java | Views: 150 | Status: DRAFT
Video -> Hibernate Tutorial | Views: 500 | Status: DRAFT
Podcast -> Java Podcast | Views: 300 | Status: DRAFT

[6] Recommendation - Newest Content
----------------------------------------------
Podcast -> Java Podcast
Video -> Hibernate Tutorial
Article -> Introduction to Java

[7] Changing Recommendation Strategy...
----------------------------------------------
Recommendation strategy changed to Most Viewed.

Video -> Hibernate Tutorial | Views: 500
Podcast -> Java Podcast | Views: 300
Article -> Introduction to Java | Views: 150

[8] Command Pattern - Publish / Undo
----------------------------------------------
Before Publish: DRAFT
After Publish: PUBLISHED
After Undo: DRAFT

[9] Command Pattern - Update Title / Undo
----------------------------------------------
Before Title Update: Introduction to Java
After Title Update: Advanced Java
After Title Undo: Introduction to Java

[10] Content Lifecycle - State Pattern
----------------------------------------------
Initial State: DRAFT
After Submit For Review: REVIEW
After Approval: PUBLISHED
After Archive: ARCHIVED

==============================================
   APPLICATION EXECUTION COMPLETED
==============================================
```

---

# 🎨 Design Patterns Summary

| Pattern       | Purpose                          | Implementation                                                 |
| ------------- | -------------------------------- | -------------------------------------------------------------- |
| **Singleton** | One `EntityManagerFactory`       | `HibernateUtil`                                                |
| **Strategy**  | Switch recommendation algorithms | `RecommendationStrategy`                                       |
| **Command**   | Encapsulate admin operations     | `PublishCommand`, `UpdateTitleCommand`                         |
| **State**     | Manage content lifecycle         | `DraftState`, `ReviewState`, `PublishedState`, `ArchivedState` |

---

# 📚 Main Concepts Demonstrated

This project demonstrates practical understanding of:

* Object-Oriented Programming
* Inheritance
* Polymorphism
* Encapsulation
* JPA
* Hibernate
* PostgreSQL
* Entity Lifecycle
* JPA Inheritance
* Polymorphic Queries
* Transactions
* Repository Pattern
* Singleton Pattern
* Strategy Pattern
* Command Pattern
* State Pattern
* SOLID Principles
* Single Responsibility Principle
* Open/Closed Principle
* Loose Coupling
* Maintainable Architecture

---

# 🎯 Learning Goals

The main goal of this project is to demonstrate how **JPA/Hibernate persistence** can be combined with **Object-Oriented Design and Design Patterns** to create a maintainable Java application.

The project focuses particularly on understanding:

```text
JPA Inheritance
      +
Polymorphism
      +
Repository
      +
Strategy
      +
Command
      +
State
      +
Hibernate Transactions
```

---

# 👨‍💻 Author

**Reza Asadipour**

Java Developer | JPA | Hibernate | PostgreSQL | Design Patterns

---

# ⭐ If You Like This Project

If this project helped you understand JPA, Hibernate, or Design Patterns, feel free to give the repository a ⭐.

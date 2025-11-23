# S3.02-JavaPatterns2 🧩

---

## 🍽️ Design Patterns — Builder & Observer 

In this practice, we continue working with **software design patterns**, essential tools for building robust, 
flexible, and maintainable applications. Each pattern solves a recurring problem, and knowing when and how to apply 
them allows you to write cleaner and more professional code.

In this assignment, you will practice two key patterns:

- **Builder (Fluent + Progressive Interface)** → for step-by-step object construction.
- **Observer** → for automatic notifications between decoupled objects.

## 📚 Proposed Exercises

[Patterns Documentation & Exercises](https://github.com/IT-Academy-Back/S3-Patterns_Java/tree/main/2-Patterns/Tasca-2)

---

##  🧱 Builder Pattern

The **Builder** pattern is a creational design pattern that helps construct **complex objects** step by step while separating:

- *How* the object is built
- From *what* the final representation looks like

It avoids long constructors, improves readability, and enables a very expressive creation flow when combined with the
Fluent Builder and Progressive Interface approach.


## 🛠️ When to Use Builder

The Builder is useful when:

- The object has many optional fields or possible configurations.
- You want to avoid constructors with many parameters ("telescoping constructors").
- You want a clear and expressive creation process using chained methods.
- The construction must follow a *mandatory order* (Progressive Interface).

---

## 👀 Observer Pattern

- The **Observer** pattern establishes a one-to-many dependency:
when one object (Observable) changes state → **all subscribed Observers are notified automatically**.

- This pattern fully decouples the sender from the receivers.


## 🛠️ When to Use Observer

- When multiple components need to react to a state change.
- When the number of observers is unknown or dynamic.
- When implementing lightweight pub-sub systems.
- When objects must remain decoupled.

---

## 💻 Technologies Used

- **Java 21** → Object-oriented programming language used to implement and test patterns.
- **IntelliJ IDEA / Visual Studio Code** → For coding, debugging, and running Java applications.
- **Git & GitHub** → Version control and repository management for collaborative development.

---

## 📋 Requirements

- Java SDK 17 or higher installed locally.
- Basic knowledge of:
  - Classes, interfaces, and inheritance in Java.
  - Object-oriented programming principles (OOP).
- A Java IDE (IntelliJ IDEA recommended).

---

## 🛠️ Installation

1. Clone the repository.
    
        git clone https://github.com/andyrouge81/S3.02-JavaPatterns2.git

2. Navigate to the project folder

        cd S3.02-JavaPatterns2

3. Open the project in your preferred IDE (e.g., IntelliJ IDEA).
4. Ensure the project uses a valid Java SDK and that the compiler recognizes the src directory as a source root.

---

## 🤝 Contributions

1. Fork the repository.
2. Create a new branch:

        git checkout -b feature/NewPattern

3. Make your changes and commit them.

        git commit -m "feat: add new design pattern example"
4. Push your branch.

        git push origin feature/NewPattern

5. Submit a Pull Request for review.

## 💌Contact

For questions or feedback, feel free to open an Issue or reach out via [GitHub Profile](https://github.com/andyrouge81)

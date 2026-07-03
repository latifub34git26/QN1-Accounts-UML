# QN1-Accounts-UML

A Java-based implementation of a community bank's accounts module based strictly on a provided UML Class Diagram specification. 

## 📌 Project Overview
This repository contains the object-oriented implementation for an account management module. It demonstrates the precise mapping of UML visual designs to production-ready Java code, utilizing key OOP concepts such as **interfaces**, **abstract classes**, **inheritance (generalization)**, and **object aggregation**.

## 🛠️ System Architecture & Design
The system structure adheres to the following relationships derived from the UML design:
* **Realization:** `Account` abstract class implements the `Statement` interface contract.
* **Generalization (Inheritance):** `SavingsAccount` and `CurrentAccount` extend the abstract `Account` class.
* **Aggregation:** `Customer` maintains a loose structural lifecycle connection with a collection of `Account` instances (1-to-many relationship).

---

## 📂 Class Details & Implementation Logic

### 1. `Statement` (Interface)
Defines the structure for generating output text.
* Method: `String generateStatement()`

### 2. `Account` (Abstract Class)
Acts as the blueprint for all bank accounts. Handles common attributes (`accountNumber`, `balance`) and provides a default implementation for standard logic.
* **Concrete Methods:** `deposit(double amount)`, `generateStatement()` (returns account number and current formatted balance).
* **Abstract Method:** `void withdraw(double amount)` forced onto subclasses to implement custom safety guardrails.

### 3. `SavingsAccount` (Subclass)
* **Rule:** Overridden `withdraw` method strictly blocks any transactions that drop the balance below `$0.00`.
* **Feature:** `addInterest(double rate)` computes and appends interest directly to the current balance.

### 4. `CurrentAccount` (Subclass)
* **Rule:** Overridden `withdraw` method allows a negative balance but strictly enforces a barrier at the specified `overdraftLimit`.

### 5. `Customer` (Class)
* Tracks a user's details and manages their multiple accounts.
* **Feature:** `totalWorth()` aggregates balances across all associated savings and current accounts to output a grand total.

---

## 🚀 How to Run and Test

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/YOUR_USERNAME/QN1-Accounts-UML.git](https://github.com/YOUR_USERNAME/QN1-Accounts-UML.git)
   cd QN1-Accounts-UML

   1. Compile the Java files:
   ```Bash
   javac *.java

   Run the Main Application test runner:
   ```Bash
   java main

   













   

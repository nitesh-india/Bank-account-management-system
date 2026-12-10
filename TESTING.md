# System Architecture

## 1. Overview

The Bank Account Management System follows a simple object-oriented architecture implemented using Java. It provides a menu-driven console interface for creating and managing bank accounts and performing basic financial operations.

The application uses an abstract parent class, two specialized account classes, and a main application class to organize its functionality.

## 2. Architecture Diagram

```text
                 USER
                   |
                   v
        +----------------------+
        |   Console Interface  |
        |   (Scanner Input)    |
        +----------------------+
                   |
                   v
        +----------------------+
        | Main Application     |
        | BankAccountManagement|
        | System               |
        +----------------------+
                   |
                   v
        +----------------------+
        |  Account Management  |
        |      Operations      |
        +----------------------+
           |        |        |
           v        v        v
       Create    Search   Transactions
       Account   Account  Deposit/Withdraw
           |        |        |
           +--------+--------+
                   |
                   v
        +----------------------+
        |    BankAccount       |
        |   (Abstract Class)   |
        +----------------------+
                   ^
                   |
          +--------+--------+
          |                 |
          v                 v
 +----------------+  +----------------+
 | SavingsAccount |  | CurrentAccount |
 +----------------+  +----------------+
          |                 |
          +--------+--------+
                   |
                   v
        +----------------------+
        | ArrayList<BankAccount>|
        |  In-Memory Storage   |
        +----------------------+
```

## 3. Main Components

### 3.1 BankAccount

`BankAccount` is the abstract parent class that defines the common properties and operations of a bank account.

**Responsibilities:**
- Store account number.
- Store account holder name.
- Maintain account balance.
- Provide getter methods.
- Implement deposit and withdrawal operations.
- Define the abstract `getAccountType()` method.
- Display account details.

### 3.2 SavingsAccount

`SavingsAccount` extends the `BankAccount` class.

**Responsibilities:**
- Represent a savings account.
- Inherit common account properties and operations.
- Override `getAccountType()` to return the account type.

### 3.3 CurrentAccount

`CurrentAccount` extends the `BankAccount` class.

**Responsibilities:**
- Represent a current account.
- Inherit common account properties and operations.
- Override `getAccountType()` to return the account type.

### 3.4 BankAccountManagementSystem

This is the main application class responsible for controlling the program.

**Responsibilities:**
- Display the main menu.
- Accept user input using `Scanner`.
- Create new bank accounts.
- Search for existing accounts.
- Display account details.
- Process deposits and withdrawals.
- Check account balances.
- Handle menu selection and application exit.

## 4. Data Management

The application uses Java's `ArrayList` collection:

```java
static ArrayList<BankAccount> accounts = new ArrayList<>();
```

This collection stores Savings Account and Current Account objects through their common parent type, `BankAccount`.

**Storage characteristics:**
- Account records are maintained in memory.
- Account searching is performed using the account number.
- Data is available only while the application is running.
- No external database or permanent file storage is currently implemented.

## 5. Application Workflow

1. The application starts and displays the main menu.
2. The user selects an operation.
3. The application accepts the required input.
4. The selected operation is processed.
5. Account details are searched when necessary.
6. The account balance is updated for valid deposit or withdrawal operations.
7. The result or an appropriate error message is displayed.
8. The application returns to the main menu or exits when requested.

## 6. Error Handling and Validation

The application uses Java exception handling to manage invalid operations.

Examples include:

- Invalid numeric input.
- Non-positive account numbers.
- Duplicate account numbers.
- Empty account holder names.
- Invalid opening balances.
- Invalid deposit or withdrawal amounts.
- Insufficient account balance.
- Invalid account type selection.

The program uses exceptions such as `NumberFormatException`, `IllegalArgumentException`, and `IllegalStateException` where appropriate.

## 7. Design Principles

The architecture demonstrates the following object-oriented design principles:

| Concept | Implementation |
|---|---|
| Encapsulation | Private account properties |
| Abstraction | Abstract `BankAccount` class |
| Inheritance | Savings and Current account subclasses |
| Polymorphism | Overridden `getAccountType()` method |
| Reusability | Common account operations in the parent class |
| Exception Handling | Validation and transaction error management |

## 8. Current Architecture Limitations

The current implementation is a standalone Java console application.

- No database connectivity.
- No permanent account storage.
- No authentication or login system.
- No graphical user interface.
- No online banking or external banking integration.

## 9. Future Architectural Improvements

The architecture can be extended in future versions by introducing:

- Database integration for permanent storage.
- Authentication and authorization.
- Transaction history management.
- Fund transfer functionality.
- A graphical user interface.
- Additional security mechanisms.

---

**Architecture Type:** Object-Oriented, Console-Based Java Application  
**Primary Language:** Java  
**Data Structure:** ArrayList  
**Application Model:** Standalone Application

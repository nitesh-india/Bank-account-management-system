# Bank Account Management System

A Java-based, console-driven application for managing bank accounts and performing essential banking operations. Built with object-oriented programming principles, the system supports account creation, account management, deposits, withdrawals, and balance inquiries.

## Overview

The **Bank Account Management System** provides a structured way to manage basic banking operations through an interactive command-line interface.

It supports two account types — Savings Account and Current Account — using an abstract parent class and inheritance. Account records are managed in memory using Java's `ArrayList` collection.

## Features

- **Account Creation** — Create Savings and Current accounts with validated account details.
- **Account Information** — Display account number, holder name, account type, and available balance.
- **Deposit Operations** — Deposit money with amount validation.
- **Withdrawal Operations** — Withdraw money while checking available balance.
- **Balance Inquiry** — Retrieve the current balance of an account.
- **Account Lookup** — Search for accounts using unique account numbers.
- **Input Validation** — Handle invalid account details and numeric inputs.
- **Exception Handling** — Manage invalid transactions and insufficient-balance conditions.
- **Duplicate Prevention** — Reject account numbers that already exist.

## Technology Stack

| Technology | Usage |
|---|---|
| Java | Application development |
| JDK | Compilation and execution |
| ArrayList | In-memory account storage |
| Scanner | Console input handling |
| Java Exception Handling | Error and transaction validation |

## OOP Concepts

The application demonstrates key object-oriented programming principles:

- **Encapsulation** — Private account fields with public getter methods.
- **Abstraction** — Abstract `BankAccount` class defining common account behaviour.
- **Inheritance** — `SavingsAccount` and `CurrentAccount` extend `BankAccount`.
- **Polymorphism** — Overridden `getAccountType()` method in account subclasses.
- **Constructors** — Initialize account objects and reuse parent-class initialization through `super()`.
- **Exception Handling** — Handle invalid amounts, insufficient balance, and invalid input.

## Project Structure

```text
Bank-Account-Management-System/
│
├── BankAccountManagementSystem.java
└── README.md
```

### Core Classes

| Class | Description |
|---|---|
| `BankAccount` | Abstract base class containing common account properties and operations |
| `SavingsAccount` | Represents a savings account |
| `CurrentAccount` | Represents a current account |
| `BankAccountManagementSystem` | Main application class containing the menu and account management logic |

## Getting Started

### Prerequisites

- Java Development Kit (JDK 8 or later)
- Command Prompt or Terminal
- Any Java-compatible code editor (optional)

### Clone the Repository

```bash
git clone https://github.com/nitesh-india/Bank-account-management-system.git
```

### Navigate to the Project Directory

```bash
cd Bank-account-management-system
```

### Compile the Application

```bash
javac BankAccountManagementSystem.java
```

### Run the Application

```bash
java BankAccountManagementSystem
```

## Application Menu

```text
================================
 BANK ACCOUNT MANAGEMENT SYSTEM
================================
1. Create New Bank Account
2. Display Account Details
3. Deposit Money
4. Withdraw Money
5. Check Account Balance
6. Exit

Enter your choice:
```

## Example Transaction

An example account transaction:

| Transaction | Amount |
|---|---:|
| Opening Balance | ₹5,000 |
| Deposit | ₹2,000 |
| Withdrawal | ₹1,000 |
| **Available Balance** | **₹6,000** |

## Current Limitations

- Account records are stored in memory using `ArrayList`.
- Data is not retained after the application terminates.
- The application does not currently use a database.
- This is a console-based application, not a live banking service.

## Future Enhancements

- Persistent storage using MySQL or another database.
- User authentication and access control.
- Transaction history and account statements.
- Fund transfers between accounts.
- Savings account interest calculation.
- Graphical interface using Java Swing or JavaFX.
- Improved data security and validation.

## License

This project is available for educational and personal learning purposes. Add a formal open-source license if you intend to permit reuse, modification, and redistribution.

---

**Built with Java and Object-Oriented Programming.**

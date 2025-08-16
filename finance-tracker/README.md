# Finance Tracker - OOP Practice

Within App.java you can define different types of accounts from Checking to Credit to Savings. Each with the underlying logic of the parent Account class which provides the base state for the accounts -- account number, balance and transaction history, the base behavior for the accounts -- withdraw, deposit and generate report. With this you can play around with each account type and using the abstract method processMonthlyUpdate() each class will exhibit different behavior that can be observed when generating a report.

The goal of this project was to hit on major points of Object-Oriented-Programming in an easy to understand Java program. This ReadMe will discuss the topics I chose to hit within OOP and explain how my code accomplishes these programming principles.

### Encapsulation

Encapsulation is a core principle demonstrated throughout this project by restricting direct access to the internal state of objects. In both the `Account` and `Transaction` classes, fields such as `accountNumber`, `balance`, and transaction details are marked as `private`. This prevents external classes from modifying these values directly, ensuring that all changes go through well-defined methods.

By providing public getter and setter methods, the classes expose only the necessary data and behavior, allowing for validation and additional logic when data is accessed or modified. For example, the `deposit` and `withdraw` methods in the `Account` class ensure that only valid transactions are processed, maintaining the integrity of the account's state.

### Abstraction

The focus of abstraction in this project is found in the `Account` system. Each account type is a subclass of the `Account` class where the common data and methods are defined for each class. To simply show polymorphic behavior each subclass has a different implementation of the `processMonthlyUpdate` method.

### Inheritance

This is shown in the subclasses `CheckingAccount`, `CreditAccount` and `SavingsAccount` inheriting the parent class properties like `accountNumber`, `balance` and `transactionHistory`. This allows the removal of redundant code and a realistic representation of how bank accounts are represented in the real world.

### Polymorphism

The subclasses overriding `processMonthlyUpdate` in their own way. There is also polymorphic behavior with the `addTransactionToHistory` method with different signatures either an item or by providing a description and amount, this exemplifies method overloading. Showing both compile-time and runtime polymorphism.

### Interfaces vs Abstract Classes

We use an abstract class for `Account` since accounts share common fields and behaviors with some differences, while we use an interface `Reportable` so unrelated classes like `Account` and `ReportService` both guarantee a reporting feature without needing to share inheritance.

### Composition vs Inheritance

Inside of the `Account` class we store a `TransactionHistory` developing a "has-a" relationship while the subclasses have an "is-a" relationship with the parent Account class.

### Access Modifiers

Fields that should not be accessed outside their class, such as sensitive data, are marked as `private`. When subclasses need direct access, fields like `balance` are marked as `protected`. This demonstrates how Java's access modifiers control visibility and encapsulation, ensuring data is only accessible where appropriate.

### Static vs Instance Members

A static counter in the `AccountUtils` class demonstrates how static members belong to the class itself and can be accessed without creating an instance. In contrast, methods like `deposit` and `withdraw` are instance members—they require an object of the `Account` class to operate, as they act on specific account data.

### Overriding

The overriding of the `toString` in the `Account` class shows the use of the `@Override` annotation to return a ua readable and informative summary of an account. The `Account` class also has an equals override to compare accounts based on accountNumber.

## SOLID Principles

#### S - Single Responsibility

The classes inside of this program are responsible for one thing. The `Account` class only handles account logic, the `Transaction` class only handles the transaction data and so on.

#### O - Open/Closed 

The `Account` class is open to extension and can easily be done with adding new account subclasses but it is closed to modification.

#### L - Liskov Substitution

All of the subclasses of `Account` can be used where an `Account` is expected.

#### I - Interface Segregation

This is shown when keeping the `Reportable` functions separate from the `Account` operations.

#### D - Dependency Inversion

This is done by passing the `Reportable` objects to reporting functions instead of concrete `Account` classes.


## Current Output
Account Report - 1
Balance: $148.00
Transaction History:
2025-08-16 | Paycheck             | $200.00
2025-08-16 | Groceries            | $50.00
2025-08-16 | Checking account fee | $2.00

Account Report - 2
Balance: $-5.60
Transaction History:
2025-08-16 | Paycheck             | $25.00
2025-08-16 | Streaming Service    | $30.00
2025-08-16 | Negative credit balance fee | $0.60

Account Report - 3
Balance: $517.50
Transaction History:
2025-08-16 | Paycheck             | $500.00
2025-08-16 | Savings account interest | $17.50
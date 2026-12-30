# Java OOP Concepts and Programs

## Overview

This folder contains Java programs demonstrating basic Object-Oriented Programming (OOP) concepts through practical examples.
# Java OOP Concepts and Definitions

## 1. Class
A class is a blueprint or template used to create objects. It contains variables and methods.

## 2. Object
An object is an instance of a class. It has its own data and can access the methods defined in the class.

## 3. Constructor
A constructor is a special block of code used to initialize an object. It has the same name as the class and does not have a return type. It executes automatically when an object is created.

## 4. Types of Constructors

- **Default Constructor:** A constructor automatically provided by Java when no constructor is written in the class.
- **No-Argument Constructor:** A user-defined constructor that does not accept any parameters.
- **Parameterized Constructor:** A constructor that accepts parameters to initialize object variables.

## 5. Constructor Overloading
Constructor overloading means defining multiple constructors in the same class with different parameter lists.

## 6. Encapsulation
Encapsulation is the process of wrapping data and methods into a single unit (class) and protecting data using access modifiers such as `private`. Getters and setters are commonly used to access and modify private variables.

## 7. Inheritance
Inheritance is an OOP concept in which one class acquires the properties and methods of another class using the `extends` keyword.

### Types of Inheritance

- **Single Inheritance:** One child class inherits from one parent class.
- **Multilevel Inheritance:** A class inherits from another child class, forming a chain of inheritance.
- **Hierarchical Inheritance:** Multiple child classes inherit from the same parent class.
- **Multiple Inheritance:** One class inherits from multiple parent classes. Java supports this through interfaces, not multiple class inheritance.

## 8. Polymorphism
Polymorphism means one name having many forms. It allows the same method name or operation to behave differently in different situations.

### Types of Polymorphism

- **Compile-Time Polymorphism:** Achieved through method overloading, where multiple methods have the same name but different parameter lists.
- **Runtime Polymorphism:** Achieved through method overriding, where a child class provides its own implementation of a parent class method.

## 9. Method Overloading
Method overloading means defining multiple methods with the same name but different parameter lists in the same class.

## 10. Method Overriding
Method overriding occurs when a child class provides its own implementation of a method already defined in its parent class.

## 11. Abstraction
Abstraction is the process of hiding implementation details and showing only essential features to the user. In Java, abstraction is achieved using abstract classes and interfaces.

## 12. Abstract Class
An abstract class is a class declared using the `abstract` keyword. It cannot be instantiated directly and can contain both abstract and non-abstract methods.

## 13. Interface
An interface is a reference type in Java that defines a contract for classes. A class implements an interface using the `implements` keyword.

## 14. Access Modifiers
Access modifiers define the visibility and accessibility of classes, variables, constructors and methods.

- **Private:** Accessible only within the same class.
- **Default:** Accessible within the same package.
- **Protected:** Accessible within the same package and by subclasses outside the package.
- **Public:** Accessible from anywhere.

## 15. this Keyword
The `this` keyword refers to the current object of a class. It is commonly used to distinguish instance variables from local variables or constructor parameters.

## 16. super Keyword
The `super` keyword refers to the immediate parent class object. It is used to access parent class variables, methods and constructors.

## Program Descriptions

1. **Abstraction.java:** Intended to demonstrate abstraction. However, class `B` does not extend abstract class `A`, so it currently only reads and prints an age.

2. **Banking.java:** A banking system demonstrating constructors, encapsulation, inheritance and method overriding.

3. **Book.java:** Uses an array of objects to store and display the names and costs of three books.

4. **Constructor.java:** Demonstrates a no-argument constructor that executes automatically when an object is created.

5. **Details.java:** Uses an array of objects to store and display the ID, age and salary of five employees.

6. **Employe.java:** Demonstrates a class and a single object to store and display one person's ID, name and salary.

7. **HInheritance.java:** Demonstrates hierarchical inheritance, where `Dog` and `Cat` both extend `Animal`.

8. **Info.java:** Demonstrates constructor overloading using constructors that accept one, two or three values.

9. **Inheritance.java:** Demonstrates single inheritance, where `E1` extends `Employe`.

10. **Modifiers.java:** Demonstrates the four access modifiers: private, default, protected and public.

11. **Multiple.java:** Demonstrates multiple inheritance using interfaces, where one class implements two interfaces.

12. **Polymorphism.java:** Demonstrates method overloading using multiple `add()` methods with different parameters.

13. **SG.java:** Demonstrates encapsulation using setters and getters to access a private variable.

## Banking System – Project Explanation

The Banking System is a simple Java project that models a bank account.

The `Bank` class stores the account number, customer name and private balance. It includes methods to deposit money, withdraw money and display account details.

The `Savings` class extends the `Bank` class, adds an interest rate, uses `super()` to call the parent constructor and overrides the `display()` method to show the interest rate as well.

The `main()` method accepts account details from the user, performs a deposit and a withdrawal, and displays the final account details.

If the withdrawal amount is greater than the available balance, the program displays **"Insufficient"**.

## Technologies Used

- Java
- JDK 17
- VS Code


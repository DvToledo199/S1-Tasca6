# Sprint 1 – Task 6 (Generics)

## General Requirements

This task focuses on understanding Java Generics through simple and progressive exercises.
All code is written in Java and executed directly from the IDE.
No command-line execution or external configuration is required.

---

## Level 1 – Exercise 1

---

## Original Statement (Catalan)

Crea una classe anomenada `NoGenericMethods` que emmagatzemi tres arguments del mateix tipus, juntament amb:

- un constructor que els inicialitzi,
- i mètodes `getElement1()`, `getElement2()`, `getElement3()` per accedir-hi.

Comprova que pots passar els arguments en qualsevol ordre al constructor.

Aquest exercici serveix per comparar després el comportament amb una versió genèrica.

---

## Description

This exercise introduces a non-generic class that stores three values of the same type.

The class does not use Java Generics and relies on a fixed data type.  
The purpose of the exercise is to demonstrate that, without generics or additional validation, Java only enforces type consistency but not semantic meaning.

By creating multiple objects and passing constructor arguments in different orders, it becomes evident that Java does not prevent logically incorrect value assignments as long as the types match.

This exercise serves as a baseline for later comparison with a generic implementation.

---

## Project Structure

- `NoGenericMethods` → Stores three values of the same type and provides getter methods to access them.

The structure is intentionally simple to focus exclusively on constructor behavior and type handling.

---

## Technologies Used

- Java
- IntelliJ IDEA

---

## Features

- Stores three values of the same type
- Initializes values through a constructor
- Provides getter methods for each value
- Allows passing constructor arguments in any order
- Demonstrates lack of semantic validation without generics

---

## Good Practices Applied

- Encapsulation using private attributes
- Clear and descriptive method names
- Constructor-based initialization
- Clean and readable class structure
- English naming conventions for variables and methods
- CamelCase for class names and lowerCamelCase for methods and attributes

---

## Notes

- This exercise is intentionally simple and limited.
- No generics are used by design.
- Logical correctness of constructor arguments is not enforced.
- The goal is to highlight the limitations of non-generic implementations before introducing Generics in subsequent exercises.
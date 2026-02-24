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

## Level 1 – Exercise 2

---

## Original Statement (Catalan)

Crea una classe `Person` amb els atributs `name`, `surname` i `age`.  
Després, crea una classe anomenada `GenericMethods` amb un mètode genèric anomenat `printElements()` que accepti tres arguments de tipus genèric i els imprimeixi per pantalla.

Al `main()` de la classe principal, crida aquest mètode amb diferents tipus de paràmetres (per exemple: un objecte `Person`, un `String` i un valor numèric primitiu).

Amb aquest exercici verificaràs que els mètodes genèrics poden acceptar qualsevol combinació de tipus i en qualsevol ordre.

---

## Description

This exercise introduces **generic methods** in Java.

A generic method named `printElements()` is implemented to accept three parameters of a generic type and print them to the console. The method is capable of handling different data types without requiring method overloading or casting.

A `Person` class is created as a regular, non-generic class and is used as one of the arguments passed to the generic method, together with a `String` and a primitive numeric value.

The purpose of this exercise is to demonstrate that generic methods can accept **any combination of types** and that Java automatically infers the appropriate type at compile time.

---

## Project Structure

- `Person` → Simple data class with name, surname, and age attributes.
- `GenericMethods` → Contains the generic method `printElements()`.
- `Main` → Entry point of the application. Demonstrates the usage of the generic method with different parameter types.

This separation keeps the code clear and focused on the learning objective.

---

## Technologies Used

- Java
- IntelliJ IDEA

---

## Features

- Generic method accepting multiple parameters
- Ability to handle different data types in a single method call
- Automatic type inference by the Java compiler
- Support for primitive values through autoboxing
- Console output of all received elements

---

## Good Practices Applied

- Clear separation of responsibilities
- Use of generics to avoid casting and method overloading
- Encapsulation of data in the `Person` class
- Descriptive class and method names
- Clean and readable code structure
- Consistent use of English naming conventions

---

## Notes

- The `Person` class is intentionally non-generic.
- The generic behavior is limited to the method, not the class.
- The exercise focuses on flexibility and type safety provided by generic methods.
- Output formatting is not relevant for this exercise; correct compilation and execution are the primary goals.

## Level 2 – Exercise 1

---

## Original Statement (Catalan)

Modifica l’exercici anterior per fer que un dels arguments del mètode genèric no sigui genèric, sinó d’un tipus fix, com ara `String`.  
Els altres dos arguments han de continuar sent genèrics.

---

## Description

This exercise refines the use of Java generics by introducing a **partially generic method**.

The generic method is modified so that one of its parameters has a fixed type (`String`), while the other two parameters remain generic. This demonstrates that generic methods do not need to be fully generic and can combine fixed and flexible types within the same method signature.

The method prints all received arguments to the console, preserving the order defined in its declaration.

---

## Project Structure

- `Person` → Regular class representing a person with name, surname, and age attributes.
- `GenericMethods` → Contains a partially generic method combining a fixed type and generic parameters.
- `Main` → Entry point of the application. Demonstrates correct usage of the partially generic method.

This structure keeps responsibilities clearly separated and focused on the learning objective.

---

## Technologies Used

- Java
- IntelliJ IDEA

---

## Features

- Partially generic method implementation
- Combination of fixed and generic parameter types
- Automatic type inference for generic parameters
- Support for primitive values through autoboxing
- Console output of all method arguments
- Readable object output using overridden `toString()`

---

## Good Practices Applied

- Clear separation of concerns
- Proper use of generics without overcomplicating the design
- Encapsulation of class attributes
- Descriptive class and method naming
- Clean and readable code
- Consistent use of English naming conventions

---

## Notes

- Only the method is partially generic; the class itself is not generic.
- The order of parameters in the method call must match the method signature.
- The `toString()` method in `Person` improves output readability but is not required for correctness.
- This exercise prepares the ground for introducing generic varargs in the next exercise.

## Level 2 – Exercise 2

---

## Original Statement (Catalan)

Adapta l’exercici anterior per fer que el mètode accepti un nombre variable
d’arguments genèrics (varargs).  
El nom del mètode pot ser `printAll()`.

**Important**

Recorda que l’ús de varargs amb genèrics pot generar advertències en compilació
(*unchecked warnings*). Informa’t sobre com afecta això a la seguretat de tipus.

---

## Description

This exercise extends the previous one by introducing **generic varargs**.

The generic method is adapted to accept a variable number of arguments of a
generic type using varargs. This allows the same method to handle one or many
parameters without changing its signature.

Inside the method, all received elements are iterated and printed one by one,
demonstrating how varargs are internally treated as an array.

The exercise also highlights that combining generics with varargs may produce
compiler warnings due to type erasure, which is a known limitation of Java.

---

## Project Structure

- `Person` → Regular class representing a person, with an overridden `toString()`.
- `GenericMethods` → Contains the generic varargs method `printAll()`.
- `Main` → Entry point of the application. Demonstrates calling the method with
  multiple arguments of different types.

---

## Technologies Used

- Java
- IntelliJ IDEA

---

## Features

- Generic method with varargs support
- Accepts any number of generic arguments
- Iterates and prints all received elements
- Automatic type inference
- Support for mixed types in a single method call
- Improved output readability via `toString()`

---

## Good Practices Applied

- Proper use of generics and varargs
- Clear distinction between single elements and collections
- Use of enhanced for-loop (`for-each`)
- Clean and readable code
- Consistent English naming conventions
- No unnecessary casting or type checks

---

## Notes

- The compiler may display unchecked warnings due to the combination of
  generics and varargs.
- These warnings are expected and do not affect the correctness of the program.
- The exercise focuses on understanding flexibility and limitations of
  generic varargs in Java.
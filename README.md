# DesignPatterns
## Types of Design Patterns 
# 1 Creational : 
    Deal with object creations mechanisams.
    1. Factory
    2. Abstract Factory
    3. Singleton
    4. Builder
    5. Prototype
# 2 Structural : 
    These patterns focus on how classes and objects are organized and related to each other.
    1. Adapater 
    2. Decorator
    3. Proxy

# 3 Behavioural :
    These patterns focus on communcation between objects
    1. Observer
    2. Strategy 
    3. Chain of Responsibility

# Scope of the project is :
    Understand the problem
    Design pattern and its theory
    Hands on real world java examples


# Factory Pattern:
    Is used to create objects without using exposing the object creation logic to the client.
    Ex: Parent interface -> C1 , C2, C3 
    Factory class --> 
        new C1();
        new C2();
        new C3();
    Clinet 1 --requests --> FactoryClass () --> C1()
    Clinet 2 --requests --> FactoryClass()  --> C3()

# Abstract factory pattern:
    Which provides an interface for creating families of objects without specifying their concrete classes.
# Factory Patterns
    Simple Factory
    Factory Method Pattern
    Abstract Factory Pattern

# Factory Method Pattern
    It defines an interface for creating objects, and allows subclasses to decide which concrete object to create.
    Factory of p

# Builder Pattern:
    That helps us create complex objects easily, by keeping the object creation process flexible , readble, and maintable.
    
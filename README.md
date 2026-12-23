# Java Basics

A hands-on collection of Java examples covering object-oriented programming, collections, and Java Stream APIs. Each example demonstrates a focused concept and includes a runnable `main` method.

## 📋 Requirements

- Java Development Kit (JDK) 21 or later
- Apache Maven
- An IDE such as Eclipse or IntelliJ IDEA (optional)

## 🚀 Getting Started

### Clone the repository

```bash
git clone https://github.com/Ajay-Vavhal/JavaBasics.git
cd JavaBasics
```

### Build the project

```bash
mvn clean test
mvn clean package
```

### Run an example

Build the project first, then run an example from the repository root:

```bat
java -cp target\classes Abstraction.Test
java -cp target\classes Interface.Test
java -cp target\classes JavaCollection.List.ListDemo
java -cp target\classes java_Streams.FilterDemo
```

Each demo is independent and can be run separately.

## 📚 Topics Covered

### Object-Oriented Programming

- Abstract classes and concrete classes
- Interfaces and default methods
- Inheritance and method overriding
- Static and instance methods

### Java Collections

- Arrays
- `ArrayList` and `LinkedList`
- `HashSet`, `LinkedHashSet`, and `TreeSet`
- `HashMap` and `LinkedHashMap`
- Collection utility methods

### Java Streams

- `filter`, `map`, and `flatMap`
- `distinct`, `count`, and `limit`
- `min`, `max`, and `reduce`
- Converting streams to arrays and collections

## 📂 Project Structure

```text
src/
├── main/
│   └── java/
│       ├── Abstraction/
│       ├── Interface/
│       ├── JavaCollection/
│       │   ├── Array/
│       │   ├── List/
│       │   ├── Map/
│       │   └── Set/
│       ├── collection_Collections/
│       ├── java_Streams/
│       └── TestDemoProject/
└── test/
    └── java/
```

## 🗂️ Examples by Package

| Package | Description | Main Example | 
|---|---|---|
| `Abstraction` | Abstract classes and inheritance | `Abstraction.Test` |
| `Interface` | Interface implementation and default methods | `Interface.Test` |
| `JavaCollection.Array` | Basic array operations | `ArrayDemo` |
| `JavaCollection.List` | `ArrayList` and `LinkedList` operations | `ListDemo`, `LinkedListDemo` |
| `JavaCollection.Set` | Set implementations and iteration | `SetDemo` |
| `JavaCollection.Map` | Map insertion, retrieval, and iteration | `HashMapDemo` |
| `collection_Collections` | `Collection` and `Collections` usage | `CollectionDemo` |
| `java_Streams` | Stream transformations and terminal operations | `FilterDemo`, `MapDemo`, `FlatMapDemo`, `Min_Max_Demo` |
| `TestDemoProject.TestDemoProject` | General Java collection practice | `App` |

## 🛠️ Configuration

The Maven configuration uses:

- Java release: 21
- Source encoding: UTF-8
- Packaging: JAR
- Test dependency: JUnit 3.8.1

## Contributing

Contributions are welcome. Feel free to fork the repository, add a Java example, and submit a pull request.

## License

No license is currently specified. Please contact the repository owner before using the examples outside this repository.

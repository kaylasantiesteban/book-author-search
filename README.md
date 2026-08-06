# Book and Author Java Project

A simple Java console application that models a book and its author. This project was created as a class assignment to practice object-oriented programming concepts such as classes, objects, constructors, encapsulation, and relationships between objects.

## What the Program Does

The application:

- Creates an `Author` with a name, email address, and gender
- Creates a `Book` with a title, author, and price
- Connects the book to its corresponding `Author` object
- Prints the author and book information to the console

## Project Structure

### `Author.java`

Defines the `Author` class and stores:

- Name
- Email address
- Gender

The class includes a constructor, getter methods, an email setter, and a `print()` method that formats the author's information.

### `Book.java`

Defines the `Book` class and stores:

- Book name
- Author
- Price

Each book contains an `Author` object, demonstrating how Java classes can be connected. The class also includes a constructor, getter methods, a price setter, and a `print()` method.

### `Main.java`

Contains the program's `main()` method. It creates an example author and book, then prints their information to the console.

## Concepts Demonstrated

- Java classes and objects
- Constructors
- Private fields and encapsulation
- Getter and setter methods
- Object composition
- Method calls
- Console output

## Requirements

- Java Development Kit (JDK) 8 or newer

To verify that Java is installed, run:

```bash
java -version
javac -version
```

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/kaylasantiesteban/book-author-search.git
```

2. Move into the project directory:

```bash
cd book-author-search
```

3. Compile the Java files:

```bash
javac Main.java Book.java Author.java
```

4. Run the program:

```bash
java Main
```

## Example Output

```text
Author Info: Mike (m) at mJones@somewhere.com
Book Info: Java for Beginners by Mike (m) at mJones@somewhere.com
```

## Possible Future Improvements

- Allow users to enter book and author information
- Store multiple books and authors
- Search for books by title or author
- Display the book's price in the output
- Add input validation and automated tests

## Author

Created by [Kayla Santiesteban](https://github.com/kaylasantiesteban) as a Java class project.

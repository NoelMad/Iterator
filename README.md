# Iterator Fundamentals Lab (Java)

This project demonstrates how to use **Iterators**, **ListIterators**, and **Custom Iterators** in Java collections. The lab focuses on understanding how to safely traverse and modify data structures like `ArrayList` and `LinkedList`, and how to create your own iterable class.

## Objectives

By completing this lab, you will learn how to:

* Use an `Iterator` to traverse a collection
* Remove elements safely while iterating
* Use a `ListIterator` to move forward and backward in a list
* Modify elements during iteration
* Implement the `Iterable` interface
* Create custom iterators with filtering

---

# Project Structure

```
Pratice_Iterator.java
```

The program contains three main tasks:

* Task 1: Basic Iterator
* Task 2: ListIterator
* Task 3: Custom Iterator (BookShelf)

---

# Task 1: Basic Iterator

This task demonstrates how to work with a standard `Iterator`.

### Features

* Creates an `ArrayList` with 10 random integers (1–100)
* Prints all numbers using an Iterator
* Removes all even numbers using an Iterator
* Prints the remaining numbers

### Concepts Practiced

* Iterator traversal
* Safe removal of elements
* Working with dynamic collections

Example logic:

```
Iterator<Integer> it = numbers.iterator();
while (it.hasNext()) {
    int num = it.next();
    if (num % 2 == 0) {
        it.remove();
    }
}
```

---

# Task 2: ListIterator

This task demonstrates how `ListIterator` works with a `LinkedList`.

### Features

* Stores student names in a `LinkedList`
* Iterates forward through the list
* Iterates backward through the list
* Replaces names starting with "A" with `"A-Student"`
* Prints the final updated list

### Concepts Practiced

* Bidirectional iteration
* Updating elements during iteration
* List-specific iterators

Key methods used:

* `hasNext()`
* `next()`
* `hasPrevious()`
* `previous()`
* `set()`

---

# Task 3: Custom Iterator (BookShelf)

This task shows how to create your own iterable class.

### Classes Included

**Book**
Represents a book with:

* Title
* Author
* Page count

**BookShelf**
A collection of books that:

* Stores books in an `ArrayList`
* Implements `Iterable<Book>`
* Provides filtered iterators

### Features

* Iterate through all books
* Iterate books by a specific author
* Iterate books with a minimum number of pages

Example:

```
for (Book book : shelf) {
    System.out.println(book);
}
```

Filtered iterator example:

```
Iterator<Book> it = shelf.iterator("Smith");
```

---

# How to Run the Program

1. Compile the program:

```
javac Pratice_Iterator.java
```

2. Run the program:

```
java Pratice_Iterator
```

---

# Example Output

```
Lab 2: Iterator Fundamentals

=== Task 1: Basic Iterator ===
Original list:
34 12 77 91 20 55 62 18 49 83
After removing even numbers:
77 91 55 49 83

=== Task 2: ListIterator ===
Forward:
Alex
Maria
Andrew
John
Alice

Backward:
Alice
John
Andrew
Maria
Alex

Final List:
A-Student
Maria
A-Student
John
A-Student
```

---

# Key Concepts Learned

Iterator vs ListIterator

| Feature               | Iterator | ListIterator |
| --------------------- | -------- | ------------ |
| Move forward          | Yes      | Yes          |
| Move backward         | No       | Yes          |
| Remove elements       | Yes      | Yes          |
| Replace elements      | No       | Yes          |
| Works with Lists only | No       | Yes          |

---

# Skills Practiced

* Java Collections Framework
* Iterators
* Data Structures
* Object-Oriented Programming
* Implementing Interfaces
* Custom Iteration Logic



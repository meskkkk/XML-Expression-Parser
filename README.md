# Data Structures Project 2 - XML Expression Parser

## Overview

This project implements a Stack-based data structure using a Singly Linked List (SLL) to parse and validate XML expressions. The program reads an XML file and processes opening and closing tags along with their values, implementing type-checking and expression validation.

## Project Structure

### Classes

#### `node.java`

Represents a single node in the linked list.

- **Fields:**
  - `value`: Stores the object data
  - `next`: Reference to the next node
- **Constructors:**
  - Default constructor
  - Constructor with value
  - Constructor with value and next node reference

#### `SLL.java` (Singly Linked List)

Implements the core linked list data structure with head and tail pointers.

- **Operations:**
  - `addToHead(Object v)`: Insert element at the beginning
  - `addToTail(Object v)`: Insert element at the end
  - `deleteFromHead()`: Remove and return first element
  - `deleteFromTail()`: Remove and return last element

#### `Stack.java`

Extends SLL to implement a Stack (LIFO - Last In First Out) data structure.

- **Operations:**
  - `push(Object x)`: Add element to top of stack
  - `pop()`: Remove and return top element
  - `top()`: View top element without removing
  - `isEmpty()`: Check if stack is empty
  - `size()`: Return number of elements

#### `Project.java`

Main program that reads and parses XML expressions.

- Reads XML file from specified path
- Uses two stacks to process XML tags and values
- Validates type matching:
  - `<o>` tags contain non-numeric values (operands)
  - `<a>` tags contain numeric values (operators)
- Exits with error if type mismatch is detected

## Features

- **Type Validation**: Ensures operands and operators conform to expected types
- **Expression Building**: Constructs expression strings from parsed XML
- **Stack-based Processing**: Uses dual stacks for tracking and processing XML elements
- **Error Handling**: Detects and reports type mismatches in the input file

## How to Run

1. Ensure the XML file is available at the specified path: `E:\\mesk\\project.xml.txt`
2. Compile all Java files:
   ```bash
   javac project/*.java
   ```
3. Run the main program:
   ```bash
   java project.Project
   ```

## Dependencies

- Java 8 or higher
- Input XML file with proper formatting

## Notes

- The file path is currently hardcoded. Modify `Project.java` if a different file location is needed.
- Type validation occurs during parsing; invalid type combinations cause program termination.

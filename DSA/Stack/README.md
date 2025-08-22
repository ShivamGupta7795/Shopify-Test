# Stack

## Overview

Stack is a linear data structure that follows the Last In First Out (LIFO) principle. Elements are added and removed from the same end, called the top of the stack.

## Core Operations

- **Push**: Add element to top of stack - O(1)
- **Pop**: Remove and return top element - O(1)
- **Peek/Top**: Return top element without removing - O(1)
- **isEmpty**: Check if stack is empty - O(1)

## Implementation

- **Array-based**: Using dynamic arrays/lists
- **Linked List-based**: Using singly linked list

## Common Use Cases

1. **Expression Evaluation**: Parsing mathematical expressions
2. **Syntax Checking**: Balanced parentheses, brackets
3. **Function Calls**: Call stack in programming languages
4. **Undo Operations**: Implementing undo functionality
5. **Backtracking**: Store states for backtrack algorithms

## Stack Patterns

1. **Monotonic Stack**: Maintain elements in increasing/decreasing order
2. **Next Greater Element**: Find next greater element for each element
3. **Valid Parentheses**: Check balanced brackets
4. **Expression Parsing**: Infix to postfix conversion

## Key Problems to Practice

- Valid Parentheses
- Min Stack
- Evaluate Reverse Polish Notation
- Generate Parentheses
- Daily Temperatures
- Largest Rectangle in Histogram
- Next Greater Element

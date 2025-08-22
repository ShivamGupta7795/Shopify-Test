# Linked List

## Overview

Linked List is a linear data structure where elements (nodes) are stored in sequence, but not in contiguous memory locations. Each node contains data and a reference (pointer) to the next node.

## Types of Linked Lists

1. **Singly Linked List**: Each node points to the next node
2. **Doubly Linked List**: Each node has pointers to both next and previous nodes
3. **Circular Linked List**: Last node points back to the first node

## Time Complexity

- **Access**: O(n) - must traverse from head
- **Search**: O(n) - linear search
- **Insertion**: O(1) if position known, O(n) to find position
- **Deletion**: O(1) if node reference known, O(n) to find node

## Common Patterns

1. **Two Pointers**: Fast and slow pointers for cycle detection
2. **Dummy Node**: Simplify edge cases in insertion/deletion
3. **Reversal**: Reverse entire list or portions
4. **Merging**: Combine multiple sorted lists
5. **Cycle Detection**: Floyd's cycle detection algorithm

## Key Techniques

- **Dummy Head**: Use dummy node to handle edge cases
- **Previous Pointer**: Keep track of previous node for deletions
- **Fast/Slow Pointers**: Find middle, detect cycles
- **Recursion**: For reversal and tree-like operations

## Key Problems to Practice

- Reverse Linked List
- Merge Two Sorted Lists
- Linked List Cycle
- Remove Nth Node From End
- Add Two Numbers
- Copy List with Random Pointer
- LRU Cache

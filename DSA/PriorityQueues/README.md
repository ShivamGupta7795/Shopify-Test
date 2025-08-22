# Priority Queues (Heaps)

## Overview

Priority Queue is an abstract data type where each element has an associated priority. Elements are served based on their priority rather than insertion order. Heaps are the most common implementation.

## Heap Properties

- **Complete Binary Tree**: All levels filled except possibly the last
- **Heap Property**: 
  - **Max Heap**: Parent ≥ children
  - **Min Heap**: Parent ≤ children

## Time Complexity

- **Insert**: O(log n)
- **Extract Min/Max**: O(log n)
- **Peek Min/Max**: O(1)
- **Build Heap**: O(n)
- **Heapify**: O(log n)

## Common Operations

1. **Insert**: Add element maintaining heap property
2. **Extract**: Remove and return min/max element
3. **Peek**: View min/max without removing
4. **Heapify**: Convert array to heap
5. **Merge**: Combine two heaps

## Applications

1. **Dijkstra's Algorithm**: Shortest path finding
2. **Huffman Coding**: Optimal prefix codes
3. **Job Scheduling**: Priority-based task scheduling
4. **K-way Merge**: Merge k sorted arrays/lists
5. **Top K Problems**: Find k largest/smallest elements

## Common Patterns

1. **K-th Element**: Find k-th largest/smallest
2. **Sliding Window Maximum**: Maintain max in sliding window
3. **Merge K Lists**: Merge k sorted linked lists
4. **Meeting Rooms**: Schedule optimization
5. **Median Finding**: Maintain running median

## Heap Variants

- **Binary Heap**: Standard implementation
- **Binomial Heap**: Supports merge efficiently
- **Fibonacci Heap**: Optimized for decrease-key operations
- **D-ary Heap**: Each node has d children

## Implementation Tips

- Use array representation for binary heap
- Parent at index i, children at 2i+1 and 2i+2
- Most languages provide built-in priority queue/heap

## Key Problems to Practice

- Kth Largest Element in Array
- Merge k Sorted Lists
- Top K Frequent Elements
- Find Median from Data Stream
- Meeting Rooms II
- Ugly Number II
- Task Scheduler

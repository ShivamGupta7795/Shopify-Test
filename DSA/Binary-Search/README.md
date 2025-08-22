# Binary Search

## Overview

Binary Search is a highly efficient searching algorithm that works on sorted arrays by repeatedly dividing the search space in half.

## Core Algorithm

- **Prerequisite**: Array must be sorted
- **Process**: Compare target with middle element, eliminate half of search space
- **Time Complexity**: O(log n)
- **Space Complexity**: O(1) iterative, O(log n) recursive

## Binary Search Variants

1. **Classic Binary Search**: Find exact target
2. **Lower Bound**: Find first occurrence of target
3. **Upper Bound**: Find last occurrence of target
4. **Search in Rotated Array**: Handle rotation in sorted array
5. **Peak Finding**: Find local maximum/minimum

## Implementation Templates

1. **Standard Template**: `left <= right`
2. **Left-biased Template**: `left < right`
3. **Right-biased Template**: Handle duplicates

## Common Patterns

1. **Search Target**: Find if target exists
2. **Search Range**: Find first and last position
3. **Search Insert Position**: Find where to insert target
4. **Search in 2D Matrix**: Apply binary search in matrix
5. **Minimize/Maximize**: Use binary search for optimization

## Advanced Applications

- **Binary Search on Answer**: Search for optimal value
- **Ternary Search**: Find maximum/minimum of unimodal function
- **Fractional Cascading**: Optimize multiple binary searches

## Key Problems to Practice

- Binary Search
- Search in Rotated Sorted Array
- Find First and Last Position
- Search Insert Position
- Find Peak Element
- Search a 2D Matrix
- Median of Two Sorted Arrays

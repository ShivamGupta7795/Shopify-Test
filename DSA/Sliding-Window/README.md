# Sliding Window

## Overview

Sliding Window is an algorithmic technique used to solve problems involving subarrays or substrings by maintaining a window that slides through the data structure.

## Types of Sliding Window

1. **Fixed Size Window**: Window size remains constant
2. **Variable Size Window**: Window size changes based on conditions
3. **Maximum Window**: Find maximum window satisfying condition
4. **Minimum Window**: Find minimum window satisfying condition

## Time Complexity

- **Typical**: O(n) - each element visited at most twice
- **Space Complexity**: O(1) to O(k) depending on problem

## Window Patterns

1. **Fixed Window**: Process every window of size k
2. **Expanding Window**: Expand window until condition violated
3. **Contracting Window**: Contract window while maintaining condition
4. **Two Pointers**: Use left and right pointers to define window

## Common Use Cases

- **Substring Problems**: Find substrings with specific properties
- **Subarray Problems**: Maximum/minimum sum subarrays
- **Frequency Problems**: Character/element frequency in window
- **Optimization Problems**: Maximum/minimum window size

## Key Techniques

- **Hash Map**: Track frequency of elements in window
- **Deque**: Maintain maximum/minimum in sliding window
- **Two Pointers**: Left and right boundaries of window

## Key Problems to Practice

- Maximum Sum Subarray of Size K
- Longest Substring Without Repeating Characters
- Minimum Window Substring
- Sliding Window Maximum
- Longest Repeating Character Replacement
- Permutation in String
- Find All Anagrams in a String

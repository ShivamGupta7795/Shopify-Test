# Bit Manipulation

## Overview

Bit manipulation involves direct manipulation of bits in binary representation of numbers. It's a powerful technique for solving problems efficiently using bitwise operations.

## Bitwise Operations

1. **AND (&)**: Returns 1 if both bits are 1
2. **OR (|)**: Returns 1 if at least one bit is 1
3. **XOR (^)**: Returns 1 if bits are different
4. **NOT (~)**: Inverts all bits
5. **Left Shift (<<)**: Shifts bits left, equivalent to multiplication by 2
6. **Right Shift (>>)**: Shifts bits right, equivalent to division by 2

## Common Bit Manipulation Tricks

### Basic Operations
- **Check if bit is set**: `(n & (1 << i)) != 0`
- **Set a bit**: `n | (1 << i)`
- **Clear a bit**: `n & ~(1 << i)`
- **Toggle a bit**: `n ^ (1 << i)`

### Advanced Tricks
- **Check if power of 2**: `(n & (n-1)) == 0`
- **Count set bits**: Brian Kernighan's algorithm
- **Find rightmost set bit**: `n & (-n)`
- **Clear rightmost set bit**: `n & (n-1)`

## XOR Properties

1. **a ^ a = 0**: XOR with itself gives 0
2. **a ^ 0 = a**: XOR with 0 gives original number
3. **XOR is commutative**: a ^ b = b ^ a
4. **XOR is associative**: (a ^ b) ^ c = a ^ (b ^ c)

## Common Patterns

1. **Finding Single Number**: Use XOR properties
2. **Subset Generation**: Use bitmask to represent subsets
3. **State Compression**: Represent states using bits
4. **Fast Arithmetic**: Use shifts for multiplication/division by powers of 2
5. **Range Queries**: Bit manipulation in segment trees

## Applications

- **Cryptography**: Encryption and hash functions
- **Compression**: Huffman coding, LZ algorithms
- **Graphics**: Color manipulation, pixel operations
- **Databases**: Bitmap indexes
- **Competitive Programming**: Optimize time and space

## Bit Manipulation in Data Structures

- **Bit Arrays**: Compact boolean arrays
- **Bloom Filters**: Probabilistic data structure
- **Trie with Bits**: Binary trie for numbers
- **Segment Trees**: Lazy propagation with bitmasks

## Key Problems to Practice

- Single Number
- Number of 1 Bits
- Counting Bits
- Sum of Two Integers
- Reverse Bits
- Power of Two
- Subsets
- Maximum XOR of Two Numbers

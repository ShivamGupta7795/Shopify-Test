# 2D Dynamic Programming

## Overview

2D Dynamic Programming extends the DP concept to problems requiring two parameters to define the state, typically involving grids, strings, or sequences with two dimensions.

## 2D DP Characteristics

- **State**: Two parameters define the subproblem dp[i][j]
- **Transition**: Current state depends on multiple previous states
- **Base Cases**: Initialize boundaries (first row, column, or diagonal)

## Common 2D DP Patterns

1. **Grid Traversal**: Path counting/optimization in 2D grid
2. **String Matching**: Compare two strings character by character
3. **Sequence Alignment**: Find optimal alignment between sequences
4. **Game Theory**: Minimax problems with two players
5. **Interval DP**: Problems on ranges [i, j]

## Classic Problem Types

### Grid Problems
- **Unique Paths**: Count paths from top-left to bottom-right
- **Minimum Path Sum**: Find path with minimum cost
- **Dungeon Game**: Minimum initial health needed

### String Problems
- **Edit Distance**: Minimum operations to transform one string to another
- **Longest Common Subsequence**: LCS between two strings
- **Regular Expression Matching**: Pattern matching with wildcards

### Interval Problems
- **Matrix Chain Multiplication**: Optimal parenthesization
- **Palindrome Partitioning**: Minimum cuts for palindrome partition

## Implementation Strategy

1. **Define State**: What does dp[i][j] represent?
2. **State Transition**: How to calculate dp[i][j]?
3. **Base Cases**: Initialize boundary conditions
4. **Fill Order**: Choose iteration order (top-down or bottom-up)
5. **Space Optimization**: Reduce from 2D to 1D if possible

## Space Optimization

- **Rolling Array**: Use only current and previous row/column
- **In-place**: Modify input array when possible
- **Diagonal Traversal**: For specific patterns

## Key Problems to Practice

- Unique Paths
- Minimum Path Sum
- Edit Distance
- Longest Common Subsequence
- Regular Expression Matching
- Interleaving String
- Distinct Subsequences
- Best Time to Buy and Sell Stock

# 1D Dynamic Programming

## Overview

Dynamic Programming (DP) is an algorithmic technique that solves complex problems by breaking them down into simpler subproblems and storing the results to avoid redundant calculations.

## Core Principles

1. **Optimal Substructure**: Optimal solution contains optimal solutions to subproblems
2. **Overlapping Subproblems**: Same subproblems are solved multiple times
3. **Memoization**: Store results of subproblems to avoid recomputation

## 1D DP Characteristics

- **State**: Single parameter defines the subproblem
- **Transition**: Relationship between current state and previous states
- **Base Case**: Known solutions for simplest subproblems

## Common 1D DP Patterns

1. **Linear DP**: Decision at each position affects future decisions
2. **Fibonacci-like**: Current state depends on previous few states
3. **Optimization**: Find maximum/minimum value
4. **Counting**: Count number of ways to achieve something

## Implementation Approaches

1. **Top-Down (Memoization)**: Recursive with caching
2. **Bottom-Up (Tabulation)**: Iterative building from base cases
3. **Space Optimization**: Use only necessary previous states

## Classic 1D DP Problems

- **Climbing Stairs**: Ways to reach top
- **House Robber**: Maximum money without adjacent houses
- **Fibonacci**: Calculate nth Fibonacci number
- **Coin Change**: Minimum coins for target amount
- **Longest Increasing Subsequence**: LIS in array

## DP State Design

- **Definition**: What does dp[i] represent?
- **Recurrence**: How to calculate dp[i] from previous states?
- **Base Case**: What are the initial values?
- **Answer**: Where is the final answer located?

## Key Problems to Practice

- Climbing Stairs
- House Robber
- Maximum Subarray (Kadane's Algorithm)
- Coin Change
- Longest Increasing Subsequence
- Word Break
- Decode Ways
- Perfect Squares

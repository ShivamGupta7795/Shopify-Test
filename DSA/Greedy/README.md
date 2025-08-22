# Greedy Algorithms

## Overview

Greedy algorithms make locally optimal choices at each step, hoping to find a global optimum. They work well for optimization problems where local optimal choices lead to globally optimal solutions.

## Greedy Choice Property

- **Local Optimum**: Choose best option available at current step
- **No Backtracking**: Once choice is made, never reconsider
- **Optimal Substructure**: Optimal solution contains optimal solutions to subproblems

## When Greedy Works

1. **Optimization Problems**: Minimize or maximize some quantity
2. **Greedy Choice Property**: Local optimum leads to global optimum
3. **Optimal Substructure**: Problem can be broken down optimally
4. **No Dependencies**: Choices don't affect each other negatively

## Common Greedy Patterns

1. **Activity Selection**: Choose maximum non-overlapping activities
2. **Fractional Knapsack**: Maximize value with weight constraint
3. **Huffman Coding**: Build optimal prefix-free codes
4. **Minimum Spanning Tree**: Kruskal's and Prim's algorithms
5. **Shortest Path**: Dijkstra's algorithm

## Greedy vs Dynamic Programming

- **Greedy**: Makes irrevocable choices, O(n log n) typical
- **DP**: Considers all possibilities, O(n²) or higher typical
- **When to use Greedy**: When local optimum guarantees global optimum

## Common Greedy Strategies

1. **Sort First**: Often need to sort by some criteria
2. **Pick Maximum/Minimum**: Choose extreme values
3. **Earliest Deadline First**: For scheduling problems
4. **Highest Value First**: For optimization problems
5. **Closest First**: For distance-based problems

## Proving Greedy Correctness

1. **Exchange Argument**: Show greedy solution is as good as any other
2. **Cut and Paste**: Modify optimal solution to match greedy
3. **Induction**: Prove greedy maintains optimality at each step

## Limitations

- Not applicable to all optimization problems
- May give suboptimal results for some problems
- Requires careful analysis to prove correctness

## Key Problems to Practice

- Activity Selection Problem
- Gas Station
- Jump Game
- Best Time to Buy and Sell Stock II
- Minimum Number of Arrows
- Task Scheduler
- Partition Labels
- Non-overlapping Intervals

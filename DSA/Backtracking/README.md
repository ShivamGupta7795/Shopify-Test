# Backtracking

## Overview

Backtracking is an algorithmic approach for solving constraint satisfaction problems by incrementally building solutions and abandoning candidates that cannot lead to a valid solution.

## Core Concept

- **Incremental Construction**: Build solution step by step
- **Constraint Checking**: Verify if partial solution can lead to complete solution
- **Backtrack**: Undo last choice and try next alternative
- **Exhaustive Search**: Explore all possible solutions systematically

## Algorithm Template

```
function backtrack(partial_solution):
    if is_complete(partial_solution):
        process_solution(partial_solution)
        return
    
    for choice in get_choices(partial_solution):
        if is_valid(choice, partial_solution):
            make_choice(choice)
            backtrack(partial_solution)
            unmake_choice(choice)  # backtrack
```

## Time Complexity

- **Worst Case**: Exponential O(b^d) where b is branching factor, d is depth
- **Optimization**: Pruning reduces actual complexity significantly

## Common Patterns

1. **Permutations**: Generate all arrangements
2. **Combinations**: Generate all selections
3. **Subset Generation**: All possible subsets
4. **Constraint Satisfaction**: N-Queens, Sudoku
5. **Path Finding**: Find all paths in maze/grid

## Optimization Techniques

- **Pruning**: Early termination of invalid branches
- **Constraint Propagation**: Reduce search space
- **Heuristics**: Choose promising branches first
- **Memoization**: Cache partial results

## Key Applications

- **Puzzle Solving**: Sudoku, N-Queens
- **Game AI**: Chess, checkers move generation
- **Scheduling**: Task assignment problems
- **Parsing**: Grammar parsing, regex matching

## Key Problems to Practice

- Generate Parentheses
- Permutations
- Combinations
- Subsets
- N-Queens
- Sudoku Solver
- Word Search
- Letter Combinations of Phone Number

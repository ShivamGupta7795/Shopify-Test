# Intervals

## Overview

Interval problems involve working with ranges or time periods, typically represented as [start, end] pairs. These problems often require sorting, merging, or finding overlaps between intervals.

## Common Interval Representations

- **Closed Interval**: [a, b] includes both endpoints
- **Open Interval**: (a, b) excludes both endpoints
- **Half-Open**: [a, b) includes start, excludes end

## Key Concepts

1. **Overlap**: Two intervals intersect
2. **Merge**: Combine overlapping intervals
3. **Insert**: Add new interval and handle overlaps
4. **Intersection**: Find common portion of intervals
5. **Coverage**: Minimum intervals to cover range

## Common Patterns

1. **Merge Intervals**: Combine overlapping intervals
2. **Insert Interval**: Add interval to non-overlapping list
3. **Interval Scheduling**: Select maximum non-overlapping intervals
4. **Meeting Rooms**: Determine if meetings can be scheduled
5. **Minimum Platforms**: Find minimum resources needed

## Sorting Strategies

- **By Start Time**: Most common for merge problems
- **By End Time**: Useful for scheduling problems
- **By Duration**: For optimization problems
- **Custom Comparator**: Based on specific requirements

## Algorithms and Techniques

1. **Greedy Approach**: For scheduling and optimization
2. **Line Sweep**: Process events in time order
3. **Priority Queue**: For dynamic scheduling
4. **Binary Search**: For insertion and queries

## Time Complexity Patterns

- **Sorting**: O(n log n) usually dominates
- **Linear Scan**: O(n) after sorting
- **Overall**: Often O(n log n)

## Edge Cases to Consider

- Empty intervals
- Single point intervals
- Completely overlapping intervals
- Adjacent intervals (touching endpoints)
- Intervals spanning entire range

## Key Problems to Practice

- Merge Intervals
- Insert Interval
- Non-overlapping Intervals
- Meeting Rooms
- Meeting Rooms II
- Minimum Number of Arrows
- Employee Free Time
- Car Pooling

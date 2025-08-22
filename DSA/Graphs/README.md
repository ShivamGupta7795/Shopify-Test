# Graphs

## Overview

Graphs are non-linear data structures consisting of vertices (nodes) connected by edges. They model relationships between entities and are fundamental to many real-world problems.

## Graph Terminology

- **Vertex/Node**: Individual element in graph
- **Edge**: Connection between two vertices
- **Directed Graph**: Edges have direction
- **Undirected Graph**: Edges are bidirectional
- **Weighted Graph**: Edges have associated weights
- **Cycle**: Path that starts and ends at same vertex

## Graph Representations

1. **Adjacency Matrix**: 2D array representation
   - Space: O(V²), Good for dense graphs
2. **Adjacency List**: List of neighbors for each vertex
   - Space: O(V + E), Good for sparse graphs
3. **Edge List**: List of all edges
   - Space: O(E), Good for algorithms processing edges

## Graph Traversal Algorithms

1. **Depth-First Search (DFS)**:
   - Time: O(V + E), Space: O(V)
   - Uses stack (recursive or iterative)

2. **Breadth-First Search (BFS)**:
   - Time: O(V + E), Space: O(V)
   - Uses queue, finds shortest path in unweighted graph

## Shortest Path Algorithms

- **Dijkstra's Algorithm**: Single-source shortest path (non-negative weights)
- **Bellman-Ford**: Single-source (handles negative weights)
- **Floyd-Warshall**: All-pairs shortest path

## Common Graph Problems

1. **Connectivity**: Check if graph is connected
2. **Cycle Detection**: Find cycles in directed/undirected graphs
3. **Topological Sort**: Order vertices in DAG
4. **Strongly Connected Components**: Find SCCs in directed graph
5. **Minimum Spanning Tree**: Kruskal's and Prim's algorithms

## Key Problems to Practice

- Number of Islands
- Clone Graph
- Course Schedule
- Pacific Atlantic Water Flow
- Surrounded Regions
- Graph Valid Tree
- Network Delay Time

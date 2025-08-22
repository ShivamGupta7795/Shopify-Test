# Trees

## Overview

Trees are hierarchical data structures consisting of nodes connected by edges. Each tree has a root node and zero or more subtrees.

## Tree Terminology

- **Root**: Top node of the tree
- **Parent**: Node that has children
- **Child**: Node connected to parent
- **Leaf**: Node with no children
- **Height**: Longest path from node to leaf
- **Depth**: Distance from root to node

## Types of Trees

1. **Binary Tree**: Each node has at most 2 children
2. **Binary Search Tree (BST)**: Left < Parent < Right
3. **Balanced Trees**: AVL, Red-Black trees
4. **N-ary Tree**: Each node can have n children
5. **Trie**: Tree for storing strings

## Tree Traversals

1. **Depth-First Search (DFS)**:
   - Preorder: Root → Left → Right
   - Inorder: Left → Root → Right
   - Postorder: Left → Right → Root

2. **Breadth-First Search (BFS)**:
   - Level-order traversal

## Common Patterns

1. **Tree Construction**: Build tree from traversals
2. **Path Problems**: Find paths with specific properties
3. **Ancestor Problems**: Lowest common ancestor
4. **Validation**: Validate BST properties
5. **Serialization**: Convert tree to/from string

## Key Algorithms

- **Tree Traversal**: DFS and BFS implementations
- **Tree Validation**: Check if valid BST
- **Path Sum**: Find paths with target sum
- **LCA**: Lowest Common Ancestor algorithms

## Key Problems to Practice

- Binary Tree Inorder Traversal
- Maximum Depth of Binary Tree
- Validate Binary Search Tree
- Lowest Common Ancestor
- Binary Tree Level Order Traversal
- Path Sum
- Serialize and Deserialize Binary Tree
